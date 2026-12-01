import os
import difflib
import pandas as pd
import javalang
import re

SCORE_DIR = "/Users/zzzh/Desktop/codetext/experimental_data/scalabrino_sc/1" 

CODE_BASE_DIR = "/Users/zzzh/Desktop/codetext/mutated_datasets_all"

ORIG_CODE_DIR = "/Users/zzzh/Desktop/codetext/readability_java_samples"

EPSILON = 0.05

def get_total_loc(code):
    return len(code.splitlines())
def get_line_diff_scope(orig_code, mut_code):
    orig_lines = orig_code.splitlines()
    mut_lines = mut_code.splitlines()
    diff = list(difflib.unified_diff(orig_lines, mut_lines, lineterm=''))
    changed_lines = sum(1 for line in diff if line.startswith('+') or line.startswith('-'))
    return max(0, changed_lines - 2)

def get_all_mutated_lines(orig_code, mut_code):
    orig_lines = orig_code.splitlines()
    mut_lines = mut_code.splitlines()
    matcher = difflib.SequenceMatcher(None, orig_lines, mut_lines)
    
    mutated_lines = set()
    for tag, i1, i2, j1, j2 in matcher.get_opcodes():
        if tag != 'equal':
            for line_idx in range(j1, j2):
                mutated_lines.add(line_idx + 1)
    return mutated_lines

def find_enclosing_method(tree, target_line):
    for path, node in tree.filter(javalang.tree.MethodDeclaration):
        if not node.position: continue
        start_line = node.position.line
        end_line = start_line
        for _, sub_node in node:
            if hasattr(sub_node, 'position') and sub_node.position:
                end_line = max(end_line, sub_node.position.line)
        if start_line <= target_line <= end_line:
            return start_line, end_line
    return target_line, target_line

def analyze_pair(operator, filename, orig_code, mut_code):
    total_loc = get_total_loc(orig_code)
    if total_loc == 0: return None

    diff_lines = get_line_diff_scope(orig_code, mut_code)
    mutated_lines = get_all_mutated_lines(orig_code, mut_code)
    if not mutated_lines:
        mutated_lines = {1}
        
    first_mut_line = min(mutated_lines)

    try:
        mut_tree = javalang.parse.parse(mut_code)
        method_start, method_end = find_enclosing_method(mut_tree, first_mut_line)
        method_lines = method_end - method_start + 1
    except Exception:
        method_lines = total_loc

    return {
        "Operator": operator,
        "Filename": filename,
        "Total_LOC": total_loc,
        "Diff_Lines": diff_lines,
        "Method_Lines": method_lines,
        "Share_Read_Diff(%)": round((diff_lines / total_loc) * 100, 2),
        "Share_Read_Method(%)": round((method_lines / total_loc) * 100, 2)
    }

def extract_op_from_filename(filename):
    match = re.search(r'_(A1|A2|B1|B2|B3|B4|C1|C2|C3)(?:_|\.)', filename)
    if match: return match.group(1)
    return None

def get_op_folder(operator):
    mapping = {
        'B1': 'B1_DeadCode', 'B2': 'B2_Obfuscation', 
        'B3': 'B3_RedundantFlow', 'B4': 'B4_RedundantBranching',
        'C1': 'C1_B1_B2', 'C2': 'C2_B2_B3', 'C3': 'C3_B3_B1'
    }
    return mapping.get(operator)

def read_code(base_path, folder, filename):
    path = os.path.join(base_path, folder, filename) if folder else os.path.join(base_path, filename)
    if os.path.exists(path):
        with open(path, 'r', encoding='utf-8', errors='ignore') as f:
            return f.read()
    return None

if __name__ == "__main__":
    if not os.path.exists(SCORE_DIR):
        print(f"Cannot find score directory: {SCORE_DIR}")
        exit(1)

    orig_scores = {}
    for f in os.listdir(SCORE_DIR):
        if f.endswith(".csv") and ("OC_Original" in f or f == "scalabrino_scores.csv"):
            try:
                df = pd.read_csv(os.path.join(SCORE_DIR, f))
                if 'file' in df.columns and 'score' in df.columns:
                    orig_scores = dict(zip(df['file'], df['score']))
                break
            except Exception as e:
                pass
                
    if not orig_scores:
        print("No original baseline scores found (OC_Original.csv).")
        exit(1)

    results = []
    
    for csv_file in os.listdir(SCORE_DIR):
        if not csv_file.endswith(".csv") or "OC_Original" in csv_file or "Summary" in csv_file:
            continue
            
        operator = extract_op_from_filename(csv_file)
        if not operator or operator.startswith('A'):
            continue
            
        op_folder = get_op_folder(operator)
        if not op_folder:
            continue

        print(f"\nProcessing: {csv_file} (Operator: {operator})...")
        
        try:
            df_scores = pd.read_csv(os.path.join(SCORE_DIR, csv_file))
            if 'file' not in df_scores.columns or 'score' not in df_scores.columns:
                continue
                
            for idx, row in df_scores.iterrows():
                fname = row['file']
                mut_score = row['score']
                orig_score = orig_scores.get(fname)
                
                if orig_score is None:
                    continue
                    
                delta = mut_score - orig_score
                

                if delta > -EPSILON:

                    orig_code = read_code(ORIG_CODE_DIR, None, fname)
                    mut_code = read_code(CODE_BASE_DIR, op_folder, fname)
                    
                    if orig_code and mut_code:
                        res = analyze_pair(operator, fname, orig_code, mut_code)
                        if res:
                            results.append(res)
                            
                print(f"  Progress: {idx+1}/{len(df_scores)}", end="\r", flush=True)
        except Exception as e:
            print(f"  Error reading {csv_file}: {e}")

    # 4. 汇总输出
    if results:
        df = pd.DataFrame(results)
        df = df.drop_duplicates(subset=['Operator', 'Filename'])
        
        df.to_csv("RQ4_Failures_Localization_Details.csv", index=False, encoding="utf-8-sig")
        
        print("\n\n" + "="*70)
        print("Successfully generated RQ4 localization details for FAILURES ONLY.")
        print("="*70)
        
        cols_to_avg = ["Total_LOC", "Diff_Lines", "Method_Lines", 
                       "Share_Read_Diff(%)", "Share_Read_Method(%)"]
        
        summary = df.groupby("Operator")[cols_to_avg].mean().round(2)
        summary.loc["ALL"] = df[cols_to_avg].mean().round(2)
        
        print(summary.to_string())
        
        summary.to_csv("RQ4_Failures_Localization_Summary.csv", encoding="utf-8-sig")
        print("\nDetailed data saved to RQ4_Failures_Localization_Details.csv")
        print("Summary data saved to RQ4_Failures_Localization_Summary.csv")
    else:
        print("\nNo failures analyzed. Check file names and paths.")