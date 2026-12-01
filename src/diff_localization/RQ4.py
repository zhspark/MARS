import os
import pandas as pd
import difflib
import re
import csv

DATASET = os.environ.get("MARS_DATASET", "1")
CSV_DIR = f"result/RQ1/dataset{DATASET}_scalabrino_score"
ORIGINAL_CODE_DIR = f"result/RQ1/mutated_dataset{DATASET}/OC_Original"
MUTATE_BASE_DIR = f"result/RQ1/mutated_dataset{DATASET}"

OUTPUT_DIR = "main_result"

TOLERANCE = 0.05


def analyze_hunks(orig_text, mut_text):
    """
    Analyze diff and count hunks and added lines.
    Core logic: only count added lines (+), deleted lines (-) are excluded.
    """
    orig_lines = orig_text.splitlines()
    mut_lines = mut_text.splitlines()
    diff = list(difflib.unified_diff(orig_lines, mut_lines, lineterm='', n=0))
    
    hunk_count = 0
    total_added_lines = 0
    
    for line in diff:
        if line.startswith('@@'):
            hunk_count += 1
        elif line.startswith('+') and not line.startswith('+++'):
            total_added_lines += 1
            
    return hunk_count, total_added_lines

def generate_diff_visualization(orig_text, mut_text, filename, orig_score, mut_score):
    """
    Generate a visual diff text block matching the format in the paper.
    """
    orig_lines = orig_text.splitlines()
    mut_lines = mut_text.splitlines()
    
    # 3 lines of context as standard
    diff = list(difflib.unified_diff(orig_lines, mut_lines, lineterm='', n=3))
    
    if not diff:
        return ""
        
    # First line: filename, original score, mutated score
    header_line = f"{filename},{orig_score},{mut_score}"
    
    # Skip the default --- and +++ headers, keep the rest (@@, context, -, +)
    diff_body = []
    for line in diff:
        if line.startswith('---') or line.startswith('+++'):
            continue
        diff_body.append(line)
        
    full_text = header_line + "\n" + "\n".join(diff_body)
    return full_text

def smart_load_csv(csv_path):
    try:
        df = pd.read_csv(csv_path)
        file_col = next((col for col in df.columns if 'file' in col.lower()), None)
        score_col = next((col for col in df.columns if 'score' in col.lower()), None)
        if not file_col or not score_col: return None
        df = df[[file_col, score_col]].copy()
        df.columns = ["file", "score"]
        df = df.dropna(subset=["score"])
        return dict(zip(df["file"].astype(str).str.strip(), df["score"]))
    except Exception as e:
        print(f"Failed to read {os.path.basename(csv_path)}: {e}")
        return None

def main():
    print("="*50)
    print(f"Checking paths...")
    print(f"CSV directory: {CSV_DIR}")
    print(f"Original code directory: {ORIGINAL_CODE_DIR}")
    print("="*50)

    if not os.path.exists(CSV_DIR):
        print(f"Cannot find CSV directory: {CSV_DIR}")
        return
        
    # 1. Identify baseline file
    base_csv = os.path.join(CSV_DIR, "scalabrino_scores.csv")
    if not os.path.exists(base_csv):
        print(f"Cannot find baseline file: {base_csv}")
        return
        
    print("🔍 Loading baseline scores (Original)...")
    orig_scores = smart_load_csv(base_csv)
    if not orig_scores: return
    
    print(f"Successfully loaded {len(orig_scores)} original scores.")

    # 2. Intelligent addressing for mutation directories
    mut_dirs = {}
    if os.path.exists(MUTATE_BASE_DIR):
        for d in os.listdir(MUTATE_BASE_DIR):
            if os.path.isdir(os.path.join(MUTATE_BASE_DIR, d)) and d != "OC_Original":
                match = re.match(r"([A-C]\d)", d)
                if match:
                    mut_dirs[match.group(1)] = d
    else:
        print(f"Cannot find mutation root directory: {MUTATE_BASE_DIR}")
        return

    # 3. Match file name rules, exclude A1 and A2
    mut_csvs = [
        f for f in os.listdir(CSV_DIR) 
        if f.startswith("scalabrino_scores_") and f.endswith(".csv") 
        and not re.search(r"scalabrino_scores_(A1|A2)\.csv", f)
    ]
    print(f"\nFound {len(mut_csvs)} B/C mutation CSVs (A class excluded), starting analysis (failures only)...\n")

    detailed_results = []
    summary_results = []
    visualization_results = [] # New: For generating visual diff CSV

    for csv_file in mut_csvs:
        # Extract B1, C1, etc.
        match = re.search(r"scalabrino_scores_([B-C]\d)\.csv", csv_file)
        if not match: continue
        
        mutation = match.group(1).upper()
        
        actual_dir_name = mut_dirs.get(mutation)
        if not actual_dir_name:
            print(f"Skipping {mutation}: No corresponding code folder found.")
            continue
            
        mut_code_dir = os.path.join(MUTATE_BASE_DIR, actual_dir_name)
        mut_scores = smart_load_csv(os.path.join(CSV_DIR, csv_file))
        if not mut_scores: continue

        all_samples = 0      
        failed_samples = 0   
        sum_hunks = 0
        sum_added_lines = 0
        missing_files = 0

        for filename, mut_score in mut_scores.items():
            if filename not in orig_scores: continue
            orig_score = orig_scores[filename]
            
            orig_path = os.path.join(ORIGINAL_CODE_DIR, filename)
            mut_path = os.path.join(mut_code_dir, filename)
            
            if not os.path.exists(orig_path) or not os.path.exists(mut_path):
                missing_files += 1
                continue
                
            all_samples += 1
            
            # Determine if failed (B/C class: not dropped enough means failure)
            is_failed = False
            if mut_score >= (orig_score - TOLERANCE): 
                is_failed = True
            
            if is_failed:
                failed_samples += 1
                
                with open(orig_path, 'r', encoding='utf-8', errors='ignore') as f: orig_code = f.read()
                with open(mut_path, 'r', encoding='utf-8', errors='ignore') as f: mut_code = f.read()
                
                hunk_count, added_lines = analyze_hunks(orig_code, mut_code)
                original_lines = len(orig_code.splitlines())
                if original_lines == 0: original_lines = 1 
                
                sum_hunks += hunk_count
                sum_added_lines += added_lines
                
                # Store in detailed results
                detailed_results.append({
                    "Mutation_ID": mutation,
                    "File_Name": filename,
                    "Hunk_Count": hunk_count,
                    "Original_Lines": original_lines, 
                    "Added_Lines": added_lines, 
                    "Original_Score": round(orig_score, 3),
                    "Mutated_Score": round(mut_score, 3),
                    "Is_Failed": 1
                })

                # Generate visual diff text and store in visualization results
                diff_text = generate_diff_visualization(
                    orig_code, mut_code, filename, round(orig_score, 3), round(mut_score, 3)
                )
                visualization_results.append({
                    "Mutation_ID": mutation,
                    "File_Name": filename,
                    "Diff_Visualization": diff_text
                })
        
        # Summary output
        if all_samples > 0:
            fail_rate = (failed_samples / all_samples) * 100
            avg_hunks_failed = round(sum_hunks / failed_samples, 2) if failed_samples > 0 else 0
            avg_added_lines_failed = round(sum_added_lines / failed_samples, 2) if failed_samples > 0 else 0

            summary_results.append({
                "Mutation": mutation,
                "Total_Samples": all_samples,
                "Failed_Samples": failed_samples,
                "Missing_Files": missing_files,
                "Avg_Hunks_Failed": avg_hunks_failed,           
                "Avg_Added_Lines_Failed": avg_added_lines_failed, 
                "Failure_Rate(%)": round(fail_rate, 2)
            })
            print(f"  {mutation} ({actual_dir_name}): Total {all_samples}, Failed {failed_samples}, Avg {avg_hunks_failed} Hunks / {avg_added_lines_failed} lines (Failure rate {round(fail_rate, 2)}%)")
        else:
            print(f"  {mutation}: Cannot find corresponding original or mutated code!")

    print("\n Saving results...")
    if detailed_results:
        details_path = os.path.join(OUTPUT_DIR, "scalabrino_hunk_details_ds1.csv")
        summary_path = os.path.join(OUTPUT_DIR, "scalabrino_hunk_summary_ds1.csv")
        vis_path = os.path.join(OUTPUT_DIR, "diff_visualization.csv")
        
        pd.DataFrame(detailed_results).to_csv(details_path, index=False, encoding="utf-8-sig")
        pd.DataFrame(summary_results).to_csv(summary_path, index=False, encoding="utf-8-sig")
        
        df_vis = pd.DataFrame(visualization_results)
        df_vis.to_csv(vis_path, index=False, encoding="utf-8-sig", quoting=csv.QUOTE_ALL)
        
        print(f"Results exported! Files: \n  {details_path}\n  {summary_path}\n  {vis_path}")
    else:
        print("No valid data generated.")

if __name__ == "__main__":
    main()