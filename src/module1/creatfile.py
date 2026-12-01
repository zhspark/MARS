import os
import shutil
from java_ast_mutator import JavaASTMutator


DATASET = os.environ.get("MARS_DATASET", "1")
INPUT_DIR = f"data/dataset{DATASET}" 
OUTPUT_ROOT = "main_result/mutated_datasets_all"

def apply_a1_line_ending(source_code: str) -> str:
    return source_code.replace('\r\n', '\n').replace('\n', '\r\n')

def apply_a2_whitespace(source_code: str) -> str:
    lines = source_code.split('\n')
    return "\n".join([line + "   " for line in lines]) + "\n\n\n"

def main():
    if not os.path.exists(INPUT_DIR):
        print(f" can not find '{INPUT_DIR}'")
        return

    mutator = JavaASTMutator()
    mutations = {
        "OC_Original": None,
        "A1_LineEnding": apply_a1_line_ending,
        "A2_Whitespace": apply_a2_whitespace,
        "B1_DeadCode": mutator.apply_b1_dead_code,
        "B2_Obfuscation": mutator.apply_b2_obfuscation,
        "B3_RedundantFlow": mutator.apply_b3_redundant_flow,
        "B4_RedundantBranching": mutator.apply_b4_redundant_branching,
        "C1_B1_B2": mutator.apply_c1_b1_b2,
        "C2_B2_B3": mutator.apply_c2_b2_b3,
        "C3_B3_B1": mutator.apply_c3_b3_b1,
    }

    os.makedirs(OUTPUT_ROOT, exist_ok=True)
    for folder_name in mutations.keys():
        os.makedirs(os.path.join(OUTPUT_ROOT, folder_name), exist_ok=True)

    java_files = [f for f in os.listdir(INPUT_DIR) if f.endswith(".java")]
    print(f"find {len(java_files)} files,in production...\n")

    success, error = 0, 0
    for idx, filename in enumerate(java_files):
        input_path = os.path.join(INPUT_DIR, filename)
        with open(input_path, "r", encoding="utf-8") as f:
            original_code = f.read()

        for folder_name, mutation_func in mutations.items():
            out_path = os.path.join(OUTPUT_ROOT, folder_name, filename)
            try:
                if mutation_func is None:
                    shutil.copy2(input_path, out_path)
                else:
                    mutated = mutation_func(original_code)
  
                    if folder_name == "A1_LineEnding":
                        with open(out_path, "w", encoding="utf-8", newline='') as f:
                            f.write(mutated)
                    else:
                        with open(out_path, "w", encoding="utf-8") as f:
                            f.write(mutated)
                success += 1
            except Exception as e:
                print(f"{filename} 的 {folder_name} failed: {e}")
                error += 1

        if (idx + 1) % 50 == 0:
            print(f"progress: {idx + 1}/{len(java_files)}")

    print("\n success")
    print(f" success: {success} files,failed: {error} files")

if __name__ == "__main__":
    main()