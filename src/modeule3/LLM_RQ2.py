import os
import random
import re  
import numpy as np
from ollama import chat
from pydantic import BaseModel, Field

from java_ast_mutator import JavaASTMutator

DATASET = os.environ.get("MARS_DATASET", "1")
INPUT_DIR = f"result/RQ1/mutated_dataset{DATASET}"
MODEL_NAME = "qwen2.5:7b" 
BUDGET = 100
MAX_FILES = 150
TEXT_TOLERANCE = 0.02
AST_TOLERANCE = 0.08 

SEEDS = [42, 43, 44, 45, 46, 47, 48, 49, 50, 51]
BASE_SEED = 42 

class ReadabilityScore(BaseModel):
    score: float = Field(..., ge=0.0, le=1.0, description="Code readability score, ranging from 0.0 to 1.0. Retain three decimal places.")

SYSTEM_PROMPT_TEMPLATE = """You are a strict Java code readability scorer.

Your task is to evaluate the "code readability" of the Java code below.

Please use a continuous score from 0.0 to 1.0 (retain three decimal places):

0.000 = Very poor readability
0.250 = Poor readability
0.500 = Fair
0.750 = Good readability
1.000 = Excellent

Focus on the following when evaluating:

1. Whether variable, method, and class names are clear
2. Whether the program structure is easy to understand
3. Whether the control flow is clear
4. Whether there is unnecessary code
5. Whether there is unnecessary complexity
6. Whether the code is easy for other programmers to read and maintain
7. Whether the code as a whole is intuitive, concise, and easy to understand

Important requirements:

- Evaluate code readability only.
- Do not decide the score directly based on whether the code functionality is useful.
- Do not compare with other code.
- Do not provide explanations.
- Do not output Markdown.
- Do not output code blocks.
- Must return JSON.
- The score must be a number between 0.0 and 1.0.
- The same code should maintain a stable score under the same scoring criteria as much as possible.

Strictly return in the following format:
{{
    "score": 0.732
}}
Java code to be evaluated:
{code_text}
"""

class LLMEvaluator:
    def __init__(self, model_name):
        self.model_name = model_name
        self.call_count = 0
        self.enforce_budget = True

    def evaluate(self, code_text):
        if self.enforce_budget and self.call_count >= BUDGET: return None
        
        self.call_count += 1
        
        full_prompt = SYSTEM_PROMPT_TEMPLATE.replace("{code_text}", code_text)
        messages = [{"role": "user", "content": full_prompt}]
        
        try:
            response = chat(
                model=self.model_name,
                messages=messages,
                format=ReadabilityScore.model_json_schema(),
                options={"temperature": 0.1, "num_predict": 64}
            )
            
            content = response.message.content.strip()
            
            # Use regex to extract the outermost {} and its content, ignoring markdown tags like ```json
            json_match = re.search(r'\{.*\}', content, re.DOTALL)
            if json_match:
                clean_json = json_match.group(0)
                result = ReadabilityScore.model_validate_json(clean_json)
                return result.score
            else:
                print(f"\n Failed to extract JSON from model output: {content}")
                return None
      
            
        except Exception as e:
            # Print the real error message to prevent silent failures in the future
            print(f"\n LLM evaluation exception occurred: {type(e).__name__} - {e}") 
            return None

def load_dataset(evaluator):
    print(f"Loading dataset (sampling at most {MAX_FILES}) and precomputing original scores...")
    if not os.path.isdir(INPUT_DIR):
        print(f" Dataset directory not found: {INPUT_DIR}")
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
        print(f"  Precomputing {i + 1}/{len(files)}: {filename}...", end="\r", flush=True)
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

    print(f"\nSuccessfully loaded {len(dataset)} valid samples.\n")
    return dataset

def generate_mutation(mutator, strategy, code):
    if strategy == "B1": return mutator.apply_b1_dead_code(code)
    elif strategy == "B2": return mutator.apply_b2_obfuscation(code)
    elif strategy == "B3": return mutator.apply_b3_redundant_flow(code)
    elif strategy == "B4": return mutator.apply_b4_redundant_branching(code)
    return code

def get_loc_bucket(loc):
    if loc < 20: return "Short"
    elif loc < 50: return "Medium"
    else: return "Long"

def run_random_text_search(dataset, evaluator, current_seed):
    evaluator.call_count = 0
    unique_failures = set()
    curve = []
    rng = random.Random(current_seed + 1)

    while evaluator.call_count < BUDGET:
        sample = rng.choice(dataset)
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
    arms = [(s, b) for s in strategies for b in buckets]

    while evaluator.call_count < BUDGET:

        strategy, bucket = rng.choice(arms)
        
        if not dataset_by_bucket[bucket]:
            continue
            
        sample = rng.choice(dataset_by_bucket[bucket])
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

    scores = {}
    attempts = {}
    for s in strategies:
        for b in buckets:
            scores[f"{s}_{b}"] = 0.0
            attempts[f"{s}_{b}"] = 0

    warmup_queue = [(s, b) for s in strategies for b in buckets]
    rng.shuffle(warmup_queue)
    
    dataset_by_bucket = {b: [s for s in dataset if get_loc_bucket(s["loc"]) == b] for b in buckets}

    while evaluator.call_count < BUDGET:
        if warmup_queue:
            strategy, target_bucket = warmup_queue.pop(0)
            if not dataset_by_bucket[target_bucket]:
                continue
            sample = rng.choice(dataset_by_bucket[target_bucket])
            bucket = target_bucket
        else:
            sample = rng.choice(dataset)
            bucket = get_loc_bucket(sample["loc"])
            
            progress = evaluator.call_count / BUDGET
            epsilon = max(0.05, 0.30 - 0.25 * progress)

            if rng.random() < epsilon:
                strategy = rng.choice(strategies)
            else:
                best_strat = None
                max_score = -float('inf')
                for s in strategies:
                    arm_key = f"{s}_{bucket}"
                    avg = scores[arm_key] / attempts[arm_key] if attempts[arm_key] > 0 else 0
                    if avg > max_score:
                        max_score = avg
                        best_strat = s
                strategy = best_strat

        arm_key = f"{strategy}_{bucket}"
        mut = generate_mutation(mutator, strategy, sample["code"])
        
        if mut == sample["code"]:
            scores[arm_key] -= 0.5
            continue

        attempts[arm_key] += 1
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
    evaluator = LLMEvaluator(MODEL_NAME)
    dataset = load_dataset(evaluator)

    if not dataset:
        print("Dataset is empty or LLM cannot score, exiting.")
        exit(1)

    print("=" * 60)
    print(f"Valid samples: {len(dataset)} | Budget: {BUDGET} calls/round | Rounds: {len(SEEDS)}")
    print(f"Evaluator: {MODEL_NAME}")
    print("=" * 60)

    all_text_curves = []
    all_ast_curves = []
    all_ctx_curves = [] 
    all_fb_curves = []

    for idx, seed in enumerate(SEEDS):
        print(f"\nRunning experiment round {idx+1}/{len(SEEDS)} (Seed = {seed})...")
        
        t_curve = run_random_text_search(dataset, evaluator, seed)
        a_curve = run_random_ast_search(dataset, evaluator, seed)
        c_curve = run_context_random_ast_search(dataset, evaluator, seed)
        f_curve = run_feedback_search(dataset, evaluator, seed)

        all_text_curves.append(t_curve)
        all_ast_curves.append(a_curve)
        all_ctx_curves.append(c_curve)
        all_fb_curves.append(f_curve)
        
        print(f"  -> Round {idx+1} completed: Text {t_curve[-1]} | AST {a_curve[-1]} | Context Random {c_curve[-1]} | Ours {f_curve[-1]}")

    avg_text = np.mean(all_text_curves, axis=0).tolist()
    avg_ast = np.mean(all_ast_curves, axis=0).tolist()
    avg_ctx = np.mean(all_ctx_curves, axis=0).tolist()
    avg_fb = np.mean(all_fb_curves, axis=0).tolist()

    print("\n" + "=" * 70)
    print("RQ2 (LLM evaluation) 10 rounds completed! Data extracted successfully (averages below):")
    print("=" * 70)
    
    print("Y-axis - Pure Text Baseline:\n", [round(v, 2) for v in avg_text])
    print("\nY-axis - Pure AST Baseline:\n", [round(v, 2) for v in avg_ast])
    print("\nY-axis - Context-Random Baseline:\n", [round(v, 2) for v in avg_ctx])
    print("\nY-axis - Feedback Search (Ours):\n", [round(v, 2) for v in avg_fb])
    print("=" * 70)