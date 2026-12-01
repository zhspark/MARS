import subprocess
import os
import csv
import re

JAR_PATH = "scalabrino_scoring_tool/rsm.jar"

DATASET = os.environ.get("MARS_DATASET", "1")
DATASET_ROOT = f"result/RQ1/mutated_dataset{DATASET}" 


OUTPUT_DIR = "main_result"

BATCH_TIMEOUT = 600
SINGLE_TIMEOUT = 30
CHUNK_SIZE = 50 


def extract_score(output, filename):
    if not output or not filename: return None
    for line in output.splitlines():
        line = line.strip()
        if not line or filename not in line: continue
        pattern = re.escape(filename) + r"\s+([-+]?(?:\d+\.\d+|\d+))\s*$"
        match = re.search(pattern, line)
        if not match: continue
        try:
            score = float(match.group(1))
        except ValueError: continue
        if 0.0 <= score <= 1.0: return score
    return None

def batch_score(dir_path, filenames):
    results = {}
    jar_dir = os.path.dirname(os.path.abspath(JAR_PATH))
    
    for i in range(0, len(filenames), CHUNK_SIZE):
        chunk = filenames[i : i + CHUNK_SIZE]
        filepaths = [os.path.join(dir_path, f) for f in chunk]
        command = ["java", "-jar", JAR_PATH] + filepaths
        
        try:
            result = subprocess.run(command, capture_output=True, text=True, timeout=BATCH_TIMEOUT, cwd=jar_dir)
            stdout = result.stdout or ""
            for filename in chunk:
                score = extract_score(stdout, filename)
                if score is not None:
                    results[filename] = {"score": score, "status": "success"}
        except subprocess.TimeoutExpired:
            print(f"  Chunk timeout, will retry individually.")
        except Exception as e:
            print(f"  Python error on chunk: {e}")

    return results

def retry_single_file(dir_path, filename):
    filepath = os.path.join(dir_path, filename)
    try:
        result = subprocess.run(["java", "-jar", JAR_PATH, filepath], capture_output=True, text=True, timeout=SINGLE_TIMEOUT, cwd=os.path.dirname(os.path.abspath(JAR_PATH)))
    except subprocess.TimeoutExpired:
        return {"score": "", "status": "timeout"}
    except Exception as e:
        return {"score": "", "status": "python_error"}

    stdout = result.stdout or ""
    score = extract_score(stdout, filename)
    if score is not None:
        return {"score": score, "status": "success"}
    return {"score": "", "status": "scorer_failed"}

def save_csv(filenames, results, output_csv):
    with open(output_csv, "w", newline="", encoding="utf-8") as f:
        writer = csv.DictWriter(f, fieldnames=["file", "score", "status"])
        writer.writeheader()
        for filename in filenames:
            item = results.get(filename, {"score": "", "status": "scorer_failed"})
            writer.writerow({"file": filename, "score": item["score"], "status": item["status"]})

def main():
    print("\n=== Scalabrino Code Readability Scoring (Batch Mode) ===")
    if not os.path.isfile(JAR_PATH):
        print(f"Cannot find JAR file: {JAR_PATH}")
        return
    if not os.path.isdir(DATASET_ROOT):
        print(f"Cannot find dataset root: {DATASET_ROOT}")
        return
        
    # 自动创建输出目录
    os.makedirs(OUTPUT_DIR, exist_ok=True)
    
    # 扫描所有子文件夹（A1_LineEnding, B1_DeadCode 等）
    subdirs = [d for d in os.listdir(DATASET_ROOT) if os.path.isdir(os.path.join(DATASET_ROOT, d))]
    subdirs.sort()
    
    print(f"Found {len(subdirs)} subdirectories inside the dataset.")
    
    for subdir in subdirs:
        subdir_path = os.path.join(DATASET_ROOT, subdir)
        files = [f for f in os.listdir(subdir_path) if f.lower().endswith(".java")]
        files.sort()
        
        if not files:
            print(f"\nSkipping {subdir}: No .java files.")
            continue
            
        # 决定输出文件名
        if subdir == "OC_Original":
            output_csv_name = "scalabrino_scores.csv"
        else:
            # 例如 subdir 是 "A1_LineEnding"，提取前面的 "A1"
            op_prefix = subdir.split("_")[0] 
            output_csv_name = f"scalabrino_scores_{op_prefix}.csv"
            
        output_csv_path = os.path.join(OUTPUT_DIR, output_csv_name)
        
        print(f"\nProcessing [{subdir}] ({len(files)} files) -> Output: {output_csv_name}")
        
        # 1. 批量跑
        results = batch_score(subdir_path, files)
        
        # 2. 对失败的挨个重试
        unresolved = [f for f in files if f not in results]
        if unresolved:
            print(f"   {len(unresolved)} files failed in batch, retrying individually...")
            for index, filename in enumerate(unresolved, start=1):
                print(f"    [{index}/{len(unresolved)}] Retrying: {filename}...", end="\r")
                results[filename] = retry_single_file(subdir_path, filename)
            print()
            
        # 3. 保存结果
        save_csv(files, results, output_csv_path)
        
        success = sum(1 for f in files if results.get(f, {}).get("status") == "success")
        print(f"  Done: {success}/{len(files)} success.")

    print(f"\n All done! Results saved in: {OUTPUT_DIR}")

if __name__ == "__main__":
    main()