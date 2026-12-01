import os
import random
import re
import subprocess
import tempfile
import numpy as np
from java_ast_mutator import JavaASTMutator

DATASET = os.environ.get("MARS_DATASET", "1")
INPUT_DIR = f"result/RQ1/mutated_dataset{DATASET}"
JAR_PATH = "/Users/zzzh/Desktop/lunwen/readability/rsm.jar"
BUDGET = 100
MAX_FILES = 150
TEXT_TOLERANCE = 0.05 
AST_TOLERANCE = 0.05
BASE_SEED = 42

SEEDS = [42, 43, 44, 45, 46,47,48,49,50,51]

class ScalabrinoEvaluator:
    def __init__(self, jar_path):
        self.jar_path = jar_path
        self.jar_dir = os.path.dirname(os.path.abspath(jar_path))
        self.call_count = 0
        self.enforce_budget = True

    def _extract_score(self, output, temp_filename):
        if not output or not temp_filename: return None
        for line in output.splitlines():
            line = line.strip()
            if temp_filename not in line: continue
            pattern = re.escape(temp_filename) + r"\s+([-+]?(?:\d+\.\d+|\d+))\s*$"
            match = re.search(pattern, line)
            if match:
                try:
                    score = float(match.group(1))
                    if 0.0 <= score <= 1.0: return score
                except ValueError: pass
        return None

    def evaluate(self, code_text):
        if self.enforce_budget and self.call_count >= BUDGET: return None
        self.call_count += 1
        fd, temp_path = tempfile.mkstemp(suffix=".java", text=True)
        temp_filename = os.path.basename(temp_path)
        try:
            with os.fdopen(fd, "w", encoding="utf-8") as f:
                f.write(code_text)
            result = subprocess.run(
                ["java", "-jar", self.jar_path, temp_path],
                capture_output=True, text=True, timeout=30, cwd=self.jar_dir
            )
            return self._extract_score(result.stdout or "", temp_filename)
        except Exception:
            return None
        finally:
            if os.path.exists(temp_path):
                try: os.remove(temp_path)
                except: pass

def get_loc_bucket(loc):
    if loc < 20: return "Short"
    elif loc < 50: return "Medium"
    else: return "Long"

def load_dataset(evaluator):
    print(f"( max select {MAX_FILES} files)")
    if not os.path.isdir(INPUT_DIR):
        print(f"no directory:{INPUT_DIR}")
        return []

    files = [f for f in os.listdir(INPUT_DIR) if f.lower().endswith(".java")]
    files.sort()

    if len(files) > MAX_FILES:
        rng = random.Random(BASE_SEED)
        files = rng.sample(files, MAX_FILES)
        files.sort()

    dataset = []
    old_budget_state = evaluator.enforce_budget
    evaluator.enforce_budget = False
    evaluator.call_count = 0

    for i, filename in enumerate(files):
        print(f" {i + 1}/{len(files)}: {filename}...", end="\r", flush=True)
        path = os.path.join(INPUT_DIR, filename)
        try:
            with open(path, "r", encoding="utf-8", errors="ignore") as file:
                code = file.read()
        except Exception:
            continue

        score = evaluator.evaluate(code)
        if score is not None:
            loc = len(code.splitlines())
            dataset.append({"filename": filename, "code": code, "orig_score": score, "loc": loc})

    evaluator.enforce_budget = old_budget_state
    evaluator.call_count = 0

    print(f"\nsuccess {len(dataset)} samples.\n")
    return dataset

def generate_mutation(mutator, strategy, code):
    if strategy == "B1": return mutator.apply_b1_dead_code(code)
    elif strategy == "B2": return mutator.apply_b2_obfuscation(code)
    elif strategy == "B3": return mutator.apply_b3_redundant_flow(code)
    elif strategy == "B4": return mutator.apply_b4_redundant_branching(code)
    return code

def run_random_text_search(dataset, evaluator, current_seed):
    evaluator.call_count = 0
    unique_failures = set()
    tested_files = set()
    curve = []
    rng = random.Random(current_seed + 1)

    while evaluator.call_count < BUDGET:
        available_samples = [s for s in dataset if s["filename"] not in tested_files]
        if not available_samples: break

        sample = rng.choice(available_samples)
        tested_files.add(sample["filename"])

        mut_code = sample["code"] + "\n// noise\n"
        score = evaluator.evaluate(mut_code)

        if score is not None:
            delta = abs(sample["orig_score"] - score)
            if delta > TEXT_TOLERANCE:
                unique_failures.add(sample["filename"])
        curve.append(len(unique_failures))

    while len(curve) < BUDGET: curve.append(len(unique_failures))
    return curve[:BUDGET]

def run_random_ast_search(dataset, evaluator, current_seed):
    evaluator.call_count = 0
    mutator = JavaASTMutator()
    unique_failures = set()
    curve = []
    strategies = ["B1", "B2", "B3", "B4"]
    rng = random.Random(current_seed + 2)

    while evaluator.call_count < BUDGET:
        sample = rng.choice(dataset)
        strategy = rng.choice(strategies)
        mut = generate_mutation(mutator, strategy, sample["code"])

        if mut == sample["code"]: continue

        score = evaluator.evaluate(mut)
        if score is not None and score >= (sample["orig_score"] - AST_TOLERANCE):
            unique_failures.add(sample["filename"])

        curve.append(len(unique_failures))

    while len(curve) < BUDGET: curve.append(len(unique_failures))
    return curve[:BUDGET]

def run_context_random_ast_search(dataset, evaluator, current_seed):
    evaluator.call_count = 0
    mutator = JavaASTMutator()
    unique_failures = set()
    curve = []
    strategies = ["B1", "B2", "B3", "B4"]
    buckets = ["Short", "Medium", "Long"]
    rng = random.Random(current_seed + 4)

    dataset_by_bucket = {b: [s for s in dataset if get_loc_bucket(s["loc"]) == b] for b in buckets}

    while evaluator.call_count < BUDGET:
        target_bucket = rng.choice(buckets)
        if not dataset_by_bucket[target_bucket]: continue
            
        sample = rng.choice(dataset_by_bucket[target_bucket])
        strategy = rng.choice(strategies)

        mut = generate_mutation(mutator, strategy, sample["code"])
        if mut == sample["code"]: continue

        score = evaluator.evaluate(mut)
        if score is not None and score >= (sample["orig_score"] - AST_TOLERANCE):
            unique_failures.add(sample["filename"])

        curve.append(len(unique_failures))

    while len(curve) < BUDGET: curve.append(len(unique_failures))
    return curve[:BUDGET]

def run_feedback_search(dataset, evaluator, current_seed):
    evaluator.call_count = 0
    mutator = JavaASTMutator()
    unique_failures = set()
    curve = []
    strategies = ["B1", "B2", "B3", "B4"]
    buckets = ["Short", "Medium", "Long"]
    rng = random.Random(current_seed + 3)

    scores = {f"{s}_{b}": 0.0 for s in strategies for b in buckets}
    attempts = {f"{s}_{b}": 0 for s in strategies for b in buckets}
    
    warmup_queue = [f"{s}_{b}" for s in strategies for b in buckets]
    rng.shuffle(warmup_queue)

    dataset_by_bucket = {b: [s for s in dataset if get_loc_bucket(s["loc"]) == b] for b in buckets}

    while evaluator.call_count < BUDGET:
        if warmup_queue:
            arm_key = warmup_queue.pop(0)
            strategy, target_bucket = arm_key.split("_")[0], arm_key.split("_")[1]
            if not dataset_by_bucket[target_bucket]: continue
            sample = rng.choice(dataset_by_bucket[target_bucket])
            bucket = target_bucket
        else:
            sample = rng.choice(dataset)
            bucket = get_loc_bucket(sample["loc"])
            
            progress = evaluator.call_count / BUDGET
            epsilon = max(0.05, 0.30 - 0.25 * progress)

            if rng.random() < epsilon:
                strategy = rng.choice(strategies)
                arm_key = f"{strategy}_{bucket}"
            else:
                current_avgs = {s: scores[f"{s}_{bucket}"] / attempts[f"{s}_{bucket}"] if attempts[f"{s}_{bucket}"] > 0 else 0 for s in strategies}
                max_s = max(current_avgs.values())
                best_strategies = [s for s in strategies if current_avgs[s] == max_s]
                strategy = rng.choice(best_strategies)
                arm_key = f"{strategy}_{bucket}"

        mut = generate_mutation(mutator, strategy, sample["code"])
        attempts[arm_key] += 1
        
        if mut == sample["code"]: continue

        score = evaluator.evaluate(mut)
        
        if score is None:
            scores[arm_key] -= 1.0
            curve.append(len(unique_failures))
            continue

        if score >= (sample["orig_score"] - AST_TOLERANCE):
            scores[arm_key] += 3.0
            unique_failures.add(sample["filename"])
        else:
            scores[arm_key] -= 0.2

        curve.append(len(unique_failures))

    while len(curve) < BUDGET: curve.append(len(unique_failures))
    return curve[:BUDGET]

if __name__ == "__main__":
    evaluator = ScalabrinoEvaluator(JAR_PATH)
    dataset = load_dataset(evaluator)

    if not dataset:
        print("NULL dataset, exiting.")
        exit(1)

    print("=" * 60)
    print(f"Valid samples: {len(dataset)} | Budget: {BUDGET} calls/round | Rounds: {len(SEEDS)} rounds")
    print("=" * 60)

    all_text_curves = []
    all_ast_curves = []
    all_ctx_ast_curves = []
    all_fb_curves = []

    for idx, seed in enumerate(SEEDS):
        print(f"\nRunning experiment round {idx+1}/{len(SEEDS)} (Seed = {seed})...")
        
        t_curve = run_random_text_search(dataset, evaluator, seed)
        a_curve = run_random_ast_search(dataset, evaluator, seed)
        c_curve = run_context_random_ast_search(dataset, evaluator, seed)
        f_curve = run_feedback_search(dataset, evaluator, seed)

        all_text_curves.append(t_curve)
        all_ast_curves.append(a_curve)
        all_ctx_ast_curves.append(c_curve)
        all_fb_curves.append(f_curve)
        
        print(f"  -> Round {idx+1} completed: Text {t_curve[-1]} | AST Random {a_curve[-1]} | Context Random {c_curve[-1]} | Ours {f_curve[-1]}")

    avg_text = np.mean(all_text_curves, axis=0).tolist()
    avg_ast = np.mean(all_ast_curves, axis=0).tolist()
    avg_ctx_ast = np.mean(all_ctx_ast_curves, axis=0).tolist()
    avg_fb = np.mean(all_fb_curves, axis=0).tolist()


    print("Y-axis - Pure Text Baseline:\n", [round(v, 2) for v in avg_text])
    print("\nY-axis - Pure AST Baseline:\n", [round(v, 2) for v in avg_ast])
    print("\nY-axis - Context-Random Baseline:\n", [round(v, 2) for v in avg_ctx_ast])
    print("\nY-axis - Feedback Search (Ours):\n", [round(v, 2) for v in avg_fb])
    print("=" * 70)