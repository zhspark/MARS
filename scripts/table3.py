import os
import pandas as pd


FOLDER_PATH = "/Users/zzzh/Desktop/codetext/mutated_datasets_all_2th/OC_Original"

data = []


for filename in os.listdir(FOLDER_PATH):
    if filename.endswith(".java"):
        filepath = os.path.join(FOLDER_PATH, filename)
        try:
            with open(filepath, 'r', encoding='utf-8', errors='ignore') as f:
                code = f.read()
                loc = len(code.splitlines())
                data.append({"filename": filename, "loc": loc})
        except Exception as e:
            print(f"读取 {filename} 失败: {e}")

# 2. 转换为 DataFrame
df = pd.DataFrame(data)

# 3. 按照你代码里的阈值分桶
df["bucket"] = df["loc"].apply(
    lambda x: "Short (<20)" if x < 20 else ("Medium (20-49)" if x < 50 else "Long (>=50)")
)

# 4. 统计数量与占比
counts = df["bucket"].value_counts()
percentages = df["bucket"].value_counts(normalize=True).round(3) * 100

# 合并结果打印
result = pd.DataFrame({"Count": counts, "Percentage (%)": percentages})
print(result)