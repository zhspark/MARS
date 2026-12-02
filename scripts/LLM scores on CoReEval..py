import os
import pandas as pd
from ollama import chat
from pydantic import BaseModel, Field
from scipy.stats import spearmanr

DATA_DIR = "data/coreeval_java_data"
MODEL_NAME = "llama3.1:8b"  # Your model name

class ReadabilityScore(BaseModel):
    score: float = Field(..., ge=1.0, le=5.0, description="Code readability score, ranging from 1.0 to 5.0. Retain two decimal places.")

SYSTEM_PROMPT = """You are a strict Java code readability scorer.

Your task is to evaluate the "code readability" of the Java code below.

Please use a continuous score from 1.0 to 5.0 (retain two decimal places):

1.0 = Very poor readability
2.0 = Poor readability
3.0 = Fair
4.0 = Good readability
5.0 = Excellent

Focus on the following when evaluating:
1. Whether variable, method, and class names are clear
2. Whether the program structure is easy to understand
3. Whether the control flow is clear
4. Whether there is unnecessary code
5. Whether there is unnecessary complexity
6. Whether the code is easy for other programmers to read and maintain

Important requirements:
- Evaluate code readability only. Do not decide the score directly based on whether the code functionality is useful.
- Do not provide any explanations.
- Must return JSON format.

Strictly return in the following format:
{
    "score": 3.50
}

Java code to be evaluated:
{code_text}
"""

def llm_evaluate(code_text):
    full_prompt = SYSTEM_PROMPT.replace("{code_text}", code_text)
    try:
        response = chat(
            model=MODEL_NAME,
            messages=[{"role": "user", "content": full_prompt}],
            format=ReadabilityScore.model_json_schema(),
            options={"temperature": 0.1, "num_predict": 64}
        )
        result = ReadabilityScore.model_validate_json(response.message.content)
        return result.score
    except Exception:
        return None

def main():
    code_csv_path = os.path.join(DATA_DIR, "Scalabrino_java_Code.csv")
    test_csv_path = os.path.join(DATA_DIR, "Scalabrino_java_Test.csv")

    if not os.path.exists(code_csv_path):
        print("Cannot find CSV file.")
        return

    df_code = pd.read_csv(code_csv_path)
    df_test = pd.read_csv(test_csv_path)

    code_col = 'code_snippet'
    score_col = 'mean_score'
    # Try to get snippet_id for tracking
    id_col = 'snippet_id' if 'snippet_id' in df_code.columns else None

    human_scores = []
    llm_scores = []
    
    detailed_results = []
    
    count = 0
    for code_row, test_row in zip(df_code.itertuples(index=False), df_test.itertuples(index=False)):
        raw_code = getattr(code_row, code_col)
        raw_score = getattr(test_row, score_col)
        
        # Skip possible null values
        if pd.isna(raw_code) or pd.isna(raw_score):
            continue
            
        code_text = str(raw_code) 
        human_score = float(raw_score)
        
        # Get sample ID, if none, use auto-incrementing count
        sample_id = getattr(code_row, id_col) if id_col else count
        
        count += 1
        print(f"  Scoring [{count}] (Human true score: {human_score:.2f})...", end="\r")
        
        llm_score = llm_evaluate(code_text)
        
        if llm_score is not None:
            human_scores.append(human_score)
            llm_scores.append(llm_score)
            
            detailed_results.append({
                "sample_id": sample_id,
                "human_score": human_score,
                "llm_score": llm_score,
                "score_diff": llm_score - human_score # Also calculate the difference
            })
        else:
            print(f"\n Sample {count} model scoring failed.")

    if detailed_results:
        df_results = pd.DataFrame(detailed_results)
        output_filename = "coreeval_llama_results.csv"
        df_results.to_csv(output_filename, index=False)
        print(f"Detailed scoring data saved to: {output_filename}")

    if len(llm_scores) > 1:
        corr, p_value = spearmanr(human_scores, llm_scores)
        print("\n" + "="*50)
        print(f"Evaluation completed! Valid sample size: {len(llm_scores)}")
        print(f"Human score mean: {sum(human_scores)/len(human_scores):.2f}")
        print(f"LLM score mean: {sum(llm_scores)/len(llm_scores):.2f}")
        print(f" Spearman correlation coefficient: {corr:.3f} (p-value: {p_value:.3e})")
        print("="*50)
    else:
        print("\nFailed to obtain enough valid scores.")

if __name__ == "__main__":
    main()
