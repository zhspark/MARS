import os
import re
import numpy as np
import pandas as pd
from scipy.stats import chi2, binomtest

DIR_DS1_CSV = "/Users/zzzh/Desktop/codetext/1234/LLM"
DIR_DS2_CSV = "/Users/zzzh/Desktop/codetext/1234/LLM2"
DIR_DS1_JAVA = "/Users/zzzh/Desktop/codetext/readability_java_samples" 
DIR_DS2_JAVA = "/Users/zzzh/Desktop/codetext/second_java_samples"
EPSILON = 0.05

SCORER_MAP = {
    'qwen2.5':'Qwen2.5', 'qwen2_5':'Qwen2.5', 'qwen2.5_7b':'Qwen2.5', 'qwen2_5_7b':'Qwen2.5',
    'llama3.1':'Llama3.1','llama3.1_8b':'Llama3.1',
    'glm4':'GLM-4','glm4_9b':'GLM-4',
    'gemma2':'Gemma2','gemma2_9b':'Gemma2',
    'scalabrino':'Scalabrino', 'scalabrino_scores':'Scalabrino'
}

OP_MAP = {
    'a1':'A1', 'a1_lineending':'A1',
    'a2':'A2', 'a2_whitespace':'A2',
    'b1':'B1', 'b1_deadcode':'B1',
    'b2':'B2', 'b2_obfuscation':'B2',
    'b3':'B3', 'b3_redundantflow':'B3',
    'b4':'B4', 'b4_redundantbranching':'B4',
    'c1':'C1', 'c1_b1_b2':'C1',
    'c2':'C2', 'c2_b2_b3':'C2',
    'c3':'C3', 'c3_b3_b1':'C3',
}

def normalise(raw):
    """Used to parse the file name of the variant operator"""
    s = str(raw).strip().lower().replace('llm_', '')
    s = re.sub(r'_+\d+$', '', s)
    for op in ('c1_b1_b2','c2_b2_b3','c3_b3_b1'):
        if s.endswith(op): 
            return SCORER_MAP.get(s[:-len(op)].rstrip('_')), OP_MAP[op]
    m = re.search(r'((?:a|b)[1-4](?:_[a-z]+)?|c[123])$', s) 
    if m: 
        return SCORER_MAP.get(s[:m.start()].rstrip('_')), OP_MAP.get(m.group(1))
    return None, None

def get_scorer_from_base(filename):
    s = str(filename).strip().lower().replace('llm_', '').replace('.csv', '')
    s = re.split(r'_oc_|_original', s)[0]
    return SCORER_MAP.get(s) or SCORER_MAP.get(s.rsplit('_', 1)[0])

def get_loc(file_path):
    try:
        with open(file_path, 'r', encoding='utf-8', errors='ignore') as f:
            return sum(1 for line in f if line.strip())
    except:
        return 50

def smart_load_csv(csv_path):
    try:
        df = pd.read_csv(csv_path)
        file_col = next((col for col in df.columns if 'file' in col.lower()), None)
        score_col = next((col for col in df.columns if 'score' in col.lower() or 'median' in col.lower()), None)
        if not file_col or not score_col: return None
        df = df[[file_col, score_col]].copy()
        df.columns = ["file", "score"]
        df = df.dropna(subset=["score"])
        return dict(zip(df["file"], df["score"]))
    except:
        return None

def build_df_for_dataset(csv_dir, java_dir, dataset_id):
    rows = []
    orig_loc = {}
    
    if os.path.exists(java_dir):
        for f in os.listdir(java_dir):
            if f.endswith(".java"):
                orig_loc[f] = get_loc(os.path.join(java_dir, f))
                
    orig_scores_dict = {}
    base_files = set()
    
    if os.path.exists(csv_dir):
        # 1. Extract original baseline scores specific to each model
        for f in os.listdir(csv_dir):
            if f.endswith(".csv") and ("OC" in f or "Original" in f or f == "scalabrino_scores.csv"):
                base_files.add(f)
                scorer_name = get_scorer_from_base(f)
                if scorer_name:
                    scores = smart_load_csv(os.path.join(csv_dir, f))
                    if scores:
                        orig_scores_dict[scorer_name] = scores
        
        # 2. Process variant files
        for f in os.listdir(csv_dir):
            if not f.endswith(".csv") or f in base_files or "Summary" in f: continue
                
            scorer, operator = normalise(f.replace('.csv', ''))
            if not scorer or not operator: continue
            
            orig_scores = orig_scores_dict.get(scorer)
            if not orig_scores:
                print(f"Warning: Cannot find the original baseline score file for {scorer}! Skipping {f}")
                continue
                
            mut_scores = smart_load_csv(os.path.join(csv_dir, f))
            if not mut_scores: continue
            
            for prog, score_var in mut_scores.items():
                if prog not in orig_scores: continue
                score_orig = orig_scores[prog]
                delta = score_var - score_orig
                loc = orig_loc.get(prog, 50)
                
                if operator.startswith('A'):
                    violated = 1 if abs(delta) > EPSILON else 0
                else:
                    violated = 1 if delta > -EPSILON else 0
                    
                rows.append({
                    "program": prog, "dataset": dataset_id, "loc": loc,
                    "scorer": scorer, "operator": operator, "violated": violated
                })
    return pd.DataFrame(rows)

def analyse(df, scorer_name, target_ops, category_name, nq=5, seed=0):
    d = df[(df.scorer == scorer_name) & df.operator.isin(target_ops)].copy()
    if d.empty: return None

    raw1 = d[d.dataset==1].violated.mean()*100 if not d[d.dataset==1].empty else 0
    raw2 = d[d.dataset==2].violated.mean()*100 if not d[d.dataset==2].empty else 0

    d['band'] = pd.qcut(d['loc'], nq, labels=False, duplicates='drop')
    g = (d.groupby(['dataset','band']).agg(n=('violated','size'), k=('violated','sum')))
    g['rate'] = g.k / g.n

    if 1 not in g.index.get_level_values(0) or 2 not in g.index.get_level_values(0):
        return None

    present = sorted(set(g.loc[1].index) & set(g.loc[2].index))
    if not present: return None
        
    w = g.loc[1,'n'].loc[present]; w = w/w.sum()          
    std2 = (g.loc[2,'rate'].loc[present]*w).sum()*100

    num = var = 0.0
    for b in present:
        a = g.loc[(1,b),'k'];    b1 = g.loc[(1,b),'n']-a
        c = g.loc[(2,b),'k'];    d1 = g.loc[(2,b),'n']-c
        n = a+b1+c+d1
        if n < 2: continue
        num += a - (a+b1)*(a+c)/n
        var += (a+b1)*(c+d1)*(a+c)*(b1+d1)/(n**2*(n-1))
    cmh_x2 = num**2/var if var>0 else np.nan
    cmh_p  = 1-chi2.cdf(cmh_x2,1) if var>0 else np.nan

    pairs, matched = [], 0
    for b in present:
        s1 = d[(d.dataset==1)&(d.band==b)].sample(frac=1, random_state=seed)
        s2 = d[(d.dataset==2)&(d.band==b)].sample(frac=1, random_state=seed)
        if len(s1) == 0 or len(s2) == 0: continue
        for i, row in enumerate(s2.itertuples()):
            donor = s1.iloc[i % len(s1)]
            pairs.append((row.violated, donor.violated))
            matched += 1
            
    b_only = sum(1 for x,y in pairs if x and not y)
    c_only = sum(1 for x,y in pairs if y and not x)
    mp = binomtest(b_only, b_only+c_only, 0.5).pvalue if b_only+c_only else np.nan

    return dict(Category=category_name, Scorer=scorer_name, 
                Raw_DS1=round(raw1,2), Raw_DS2=round(raw2,2),
                Std_DS2=round(std2,2), Shift=round(std2-raw2,2),
                CMH_X2=round(cmh_x2,2), CMH_p=cmh_p,
                Matched=matched, Match_p=mp, Bands=len(present))


if __name__ == "__main__":
    print("Processing datasets...")
    df1 = build_df_for_dataset(DIR_DS1_CSV, DIR_DS1_JAVA, dataset_id=1)
    df2 = build_df_for_dataset(DIR_DS2_CSV, DIR_DS2_JAVA, dataset_id=2)
    df = pd.concat([df1, df2], ignore_index=True)
    
    if len(df) == 0:
        print("Severe error: No data!")
        exit()

    print("\n=== Failure rate diagnosis for Class A operators (should be very low) ===")
    for sc in ['Scalabrino', 'Qwen2.5', 'Llama3.1', 'GLM-4', 'Gemma2']:
        d = df[(df.scorer==sc) & (df.operator.isin(['A1', 'A2']))]
        if not d.empty:
            r1 = d[d.dataset==1].violated.mean()*100
            r2 = d[d.dataset==2].violated.mean()*100
            print(f"  {sc:11s} | DS1: {r1:5.2f}% | DS2: {r2:5.2f}%")
    
    print("\n")

    OPS_A = ['A1', 'A2']
    OPS_BC = ['B1', 'B2', 'B3', 'B4', 'C1', 'C2', 'C3']
    SCORERS = ['Scalabrino', 'Qwen2.5', 'Llama3.1', 'GLM-4', 'Gemma2']

    results = []
    print("Performing statistical analysis for Class B/C (directional operators)...")
    for s in SCORERS:
        res = analyse(df, s, OPS_BC, "Directional (B/C)")
        if res: results.append(res)

    print("Performing statistical analysis for Class A (invariance operators)...")
    for s in SCORERS:
        res = analyse(df, s, OPS_A, "Invariance (A)")
        if res: results.append(res)
            
    if results:
        out_df = pd.DataFrame(results)
        out_df['CMH_p'] = out_df['CMH_p'].apply(lambda x: f"{x:.2e}" if pd.notna(x) else "NaN")
        out_df['Match_p'] = out_df['Match_p'].apply(lambda x: f"{x:.2e}" if pd.notna(x) else "NaN")
        
        cols = ['Category', 'Scorer', 'Raw_DS1', 'Raw_DS2', 'Std_DS2', 'Shift', 'CMH_X2', 'CMH_p', 'Matched', 'Match_p', 'Bands']
        out_df = out_df[cols]
        
        print("\n === Final analysis results ===")
        print(out_df.to_string(index=False))
    else:
        print("\nNo analysis results generated.")