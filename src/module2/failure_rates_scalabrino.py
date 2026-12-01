import os
import pandas as pd
import re

DATASET = os.environ.get("MARS_DATASET", "1")
CSV_DIR = f"result/RQ1/dataset{DATASET}_scalabrino_score" 
EPSILON = 0.05

def smart_load_csv(csv_path):

    try:
        df = pd.read_csv(csv_path)
        file_col = next((col for col in df.columns if 'file' in col.lower()), None)
        score_col = next((col for col in df.columns if 'score' in col.lower() or 'median' in col.lower()), None)
        
        if not file_col or not score_col:
            return None
            
        df = df[[file_col, score_col]].copy()
        df.columns = ["file", "score"]
        df = df.dropna(subset=["score"])
        return dict(zip(df["file"], df["score"]))
    except Exception:
        return None

def main():
    if not os.path.exists(CSV_DIR):
        print(f"can not find directory: {CSV_DIR}")
        return

    csv_files = [f for f in os.listdir(CSV_DIR) if f.endswith(".csv")]
    
    baseline_dict = {}
    operator_files = []
    llm_pattern = re.compile(r"^LLM_(.+?)_(OC|A1|A2|B1|B2|B3|B4|C1_B1_B2|C2_B2_B3|C3_B3_B1)(?:_.*?)?\.csv$")
    scal_pattern = re.compile(r"^scalabrino_scores(?:_(.+))?\.csv$")

    for f in csv_files:
        match_llm = llm_pattern.match(f)
        if match_llm:
            model_name = match_llm.group(1)
            op_name = match_llm.group(2)
            if op_name == "OC":
                baseline_dict[f"LLM_{model_name}"] = f
            else:
                operator_files.append({"Scorer": f"LLM_{model_name}", "Operator": op_name, "File": f})
            continue
        match_scal = scal_pattern.match(f)
        if match_scal:
            op_name = match_scal.group(1)
            if op_name is None:
                baseline_dict["Scalabrino"] = f
            else:
                operator_files.append({"Scorer": "Scalabrino", "Operator": op_name, "File": f})

    if not operator_files:
        print(f"no operator files found in {CSV_DIR}")
        return

    all_summary_results = []
    loaded_baselines = {}

    for item in operator_files:
        scorer = item["Scorer"]
        op = item["Operator"]
        file_path = os.path.join(CSV_DIR, item["File"])
        
        if scorer not in baseline_dict:
            continue
            
        if scorer not in loaded_baselines:
            loaded_baselines[scorer] = smart_load_csv(os.path.join(CSV_DIR, baseline_dict[scorer]))
        orig_dict = loaded_baselines[scorer]
        if not orig_dict: continue

        mut_dict = smart_load_csv(file_path)
        if mut_dict is None: continue

        total_samples = 0
        failure_count = 0
        
        for file_name, mut_score in mut_dict.items():
            if file_name not in orig_dict: 
                continue
            orig_score = orig_dict[file_name]
            total_samples += 1
            delta = mut_score - orig_score
            
            if op.startswith('A'):
                if abs(delta) > EPSILON: failure_count += 1
            else:
                if delta > -EPSILON: failure_count += 1
                    
        if total_samples > 0:
            fail_rate = (failure_count / total_samples) * 100
            all_summary_results.append({
                "Scorer": scorer, "Operator": op, "Tolerance": EPSILON,
                "Total_Samples": total_samples, "Failure": failure_count,
                "Failure_Rate(%)": round(fail_rate, 2)
            })


    if all_summary_results:
        df_summary = pd.DataFrame(all_summary_results)
        df_summary = df_summary.sort_values(by=["Scorer", "Operator"])
        cols = ["Scorer", "Operator", "Tolerance", "Total_Samples", "Failure", "Failure_Rate(%)"]
        df_summary = df_summary[cols]
        
        df_llm = df_summary[df_summary['Scorer'].str.startswith('LLM_')]
        df_scal = df_summary[~df_summary['Scorer'].str.startswith('LLM_')]
        
        OUTPUT_DIR = "main_result"

        if not df_llm.empty:
            llm_output = os.path.join(OUTPUT_DIR, "LLM_failure_rates.csv")
            df_llm.to_csv(llm_output, index=False, encoding="utf-8-sig")
            print(f"success save: {llm_output}")
            
        if not df_scal.empty:
            scal_output = os.path.join(OUTPUT_DIR, "scalabrino_failure_rates.csv")
            df_scal.to_csv(scal_output, index=False, encoding="utf-8-sig")
            print(f"success save: {scal_output}")

    else:
        print("no summary results to save.")

if __name__ == "__main__":
    main()