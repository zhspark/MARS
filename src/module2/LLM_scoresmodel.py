import os
import pandas as pd
from ollama import chat
from pydantic import BaseModel, Field
from typing import Optional
import numpy as np
from tqdm import tqdm

MODELS = [
    "gemma2:9b",
    "llama3.1:8b",
    "glm4:9b",
    "qwen2.5:7b"
]

SAMPLE_TIMES = 5            
DATASET = os.environ.get("MARS_DATASET", "1")
INPUT_DIR = f"result/RQ1/mutated_dataset{DATASET}" 

OUTPUT_DIR = "main_result" 


class ReadabilityScore(BaseModel):
    score: float = Field(
        ..., 
        ge=0.0, le=1.0, 
        description="Code readability score, ranging from 0.0 to 1.0. Retain three decimal places."
    )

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

def evaluate_single_call(code: str, model_name: str) -> Optional[float]:
    full_prompt = SYSTEM_PROMPT_TEMPLATE.replace("{code_text}", code)
    messages = [{"role": "user", "content": full_prompt}]
    
    try:
        response = chat(
            model=model_name,
            messages=messages,
            format=ReadabilityScore.model_json_schema(),
            options={
                "temperature": 0.1,     
                "num_predict": 64       
            }
        )
        result = ReadabilityScore.model_validate_json(response.message.content)
        return result.score
    except Exception as e:
        return None

def main():
    if not os.path.exists(INPUT_DIR):
        print(f" No files found in {INPUT_DIR}")
        return

    for root, dirs, files in os.walk(INPUT_DIR):
        java_files = [f for f in files if f.endswith(".java")]
        
        if not java_files:
            continue
            
        folder_name = os.path.basename(root)

        for model in MODELS:
            safe_model_name = model.replace(':', '_')
            
            # 将输出路径拼接到 main_result 文件夹下
            OUTPUT_CSV = os.path.join(OUTPUT_DIR, f"LLM_{safe_model_name}_{folder_name}.csv")
            
            processed_files = set()
            if os.path.exists(OUTPUT_CSV):
                try:
                    df_existing = pd.read_csv(OUTPUT_CSV)
                    # 过滤掉没有分数的行，确保失败的文件下次还能重试
                    df_existing = df_existing.dropna(subset=['score'])
                    processed_files = set(df_existing["file"].tolist())
                    print(f"\n [{model}] in {folder_name} already processed {len(processed_files)} valid files, skipping.")
                except Exception:
                    pass

            files_to_run = [f for f in java_files if f not in processed_files]
            if not files_to_run:
                print(f"[{model}] in {folder_name} already completed, skipping.")
                continue

            print(f"\n >>> Starting to run model: {model} on {folder_name} (remaining {len(files_to_run)} files)")
            
            for filename in tqdm(files_to_run, desc=f"{model} ({folder_name})"):
                filepath = os.path.join(root, filename)
                try:
                    with open(filepath, "r", encoding="utf-8") as f:
                        code = f.read()
                except Exception:
                    continue

                scores = []
                for _ in range(SAMPLE_TIMES):
                    score = evaluate_single_call(code, model)
                    if score is not None:
                        scores.append(score)
                
                final_score = round(float(np.median(scores)), 3) if scores else None
                std_score = round(float(np.std(scores)), 3) if scores else None

                row = {
                    "file": filename,
                    "model": model,
                    "score": final_score, 
                    "std": std_score
                }
                df_row = pd.DataFrame([row])
                header = not os.path.exists(OUTPUT_CSV)
                
                # 保存到目标路径
                df_row.to_csv(OUTPUT_CSV, mode='a', header=header, index=False, encoding="utf-8")

if __name__ == "__main__":
    main()