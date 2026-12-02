import pandas as pd


CSV_PATH_DS1 = "result/RQ4/scalabrino_hunk_details_ds1.csv" 

CSV_PATH_DS2 = "result/RQ4/scalabrino_hunk_details_ds2.csv" 



def generate_table_13(csv_path, dataset_id):
    print(f"\n正在计算 Dataset {dataset_id} 的数据...")
    try:
        df = pd.read_csv(csv_path)
    except FileNotFoundError:
        print(f" 找不到文件: {csv_path}。请检查配置区的路径是否正确！")
        return None

    bc_df = df[df['Mutation'].str.startswith(('B', 'C'))].copy()
    
    results = []
    
    for op in sorted(bc_df['Mutation'].unique()):
        sub_df = bc_df[bc_df['Mutation'] == op]
        
        # 1. n: 样本数
        n = len(sub_df)
        if n == 0: continue
        
        # 2. Blocks: 平均 Hunk 数
        blocks = sub_df['Hunk_Count'].mean()
        
        # 3. Single block: 只有一个 Hunk 的占比
        single_block_pct = (sub_df['Hunk_Count'] == 1).sum() / n * 100
        
        # 4. Reduction: 缩减率
        valid_df = sub_df[sub_df['Original_Lines'] > 0]
        reductions = ((valid_df['Original_Lines'] - valid_df['Added_Lines']) / valid_df['Original_Lines']) * 100
        
        red_mean = reductions.mean()
        red_median = reductions.median()
        red_q1 = reductions.quantile(0.25)
        red_q3 = reductions.quantile(0.75)
        
        results.append({
            "Dataset": dataset_id,
            "Operator": op,
            "n": n,
            "Blocks": round(blocks, 2),
            "Single block": f"{round(single_block_pct, 1)}%",
            "Reduction,mean": f"{round(red_mean, 2)}%",
            "Median": f"{round(red_median, 2)}%",
            "Q1": f"{round(red_q1, 2)}%",
            "Q3": f"{round(red_q3, 2)}%"
        })
        
    res_df = pd.DataFrame(results)
    if not res_df.empty:
        print(res_df.to_string(index=False))

    return res_df

if __name__ == "__main__":
    # 调用函数，传入配置区里的路径
    df1 = generate_table_13(CSV_PATH_DS1, 1)
    df2 = generate_table_13(CSV_PATH_DS2, 2)

    # 如果两个数据集都成功读取，把它们合并保存，方便直接复制进论文
    if df1 is not None and df2 is not None:
        final_table = pd.concat([df1, df2], ignore_index=True)
        final_table.to_csv("Table13_BC_Operators_Final.csv", index=False, encoding="utf-8-sig")
        print("\n成功！完整表格已保存为 Table13_BC_Operators_Final.csv。")
