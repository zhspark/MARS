import os
import pandas as pd
import numpy as np
from ollama import chat
from pydantic import BaseModel, Field
import random


INPUT_DIR = "readability_java_samples"  # Your original code folder
MODEL_NAME = "gemma2:9b"               # Your model
SAMPLE_SIZE = 60                       


class ReadabilityScore(BaseModel):
    score: float = Field(..., ge=0.0, le=1.0)

SYSTEM_PROMPT= """You are a strict Java code readability scorer.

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

def get_single_score(code):
    try:
        res = chat(model=MODEL_NAME, messages=[{"role": "user", "content": SYSTEM_PROMPT.replace("{code_text}", code)}],
                   format=ReadabilityScore.model_json_schema(), options={"temperature": 0.1})
        return ReadabilityScore.model_validate_json(res.message.content).score
    except:
        return None

def main():
    files = [f for f in os.listdir(INPUT_DIR) if f.endswith(".java")]
    random.seed(42)
    sampled_files = random.sample(files, min(SAMPLE_SIZE, len(files)))
    
    results = []
    print(f"Starting 5 repeated scoring tests on {len(sampled_files)} files...")
    
    for f in sampled_files:
        with open(os.path.join(INPUT_DIR, f), 'r', encoding='utf-8', errors='ignore') as file:
            code = file.read()
            
        scores = []
        for _ in range(5):
            s = get_single_score(code)
            if s is not None: scores.append(s)
            
        if len(scores) == 5:
            r_ref = max(scores) - min(scores) # Range
            results.append({"file": f, "scores": scores, "R_ref": r_ref})
            print(f"  {f}: 5 scores {scores} -> R_ref = {r_ref:.4f}")
            
    # Statistical results
    df = pd.DataFrame(results)
    print("\n" + "="*50)
    print("Statistical results (data for the paper):")
    print(f"Total tested files: {len(df)}")
    print(f"Mean range (Mean R_ref): {df['R_ref'].mean():.4f}")
    print(f"Median range (Median R_ref): {df['R_ref'].median():.4f}")
    print(f"90% of files have a range less than: {df['R_ref'].quantile(0.9):.4f}")
    print(f"95% of files have a range less than: {df['R_ref'].quantile(0.95):.4f}")
    print(f"Max range (Max R_ref): {df['R_ref'].max():.4f}")
    print("="*50)

    df.to_csv("gemma_R_ref.csv", index=False)

if __name__ == "__main__":
    main()