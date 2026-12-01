import csv, subprocess, tempfile, re
from pathlib import Path
from collections import Counter

BASE_DIR = Path("/Users/zzzh/Desktop/codetext/mutated_datasets_all_2th")

ORIGINAL_DIR = BASE_DIR / "OC_Original" 

# Java 编译命令
JAVAC = ["javac", "-proc:none", "-nowarn", "-d"] 

def compile_ok(path):
    with tempfile.TemporaryDirectory() as out:
        try:

            r = subprocess.run(JAVAC + [out, str(path)],
                               capture_output=True, text=True, timeout=30)
            return r.returncode == 0, r.stderr.strip().splitlines()[:2]
        except subprocess.TimeoutExpired:
            return False, ["Compilation Timeout"]
        except Exception as e:
            return False, [str(e)]

def extract_operator(folder_name):

    match = re.match(r'^([A-C][1-4])', folder_name)
    return match.group(1) if match else folder_name

# 用于 B2 算子检测变量名的正则表达式
ID_RE = re.compile(r'\b[A-Za-z_$][A-Za-z0-9_$]*\b')

def main():
    if not BASE_DIR.exists():
        print(f"找不到根目录: {BASE_DIR}")
        return

    if not ORIGINAL_DIR.exists():
        print(f"找不到原始代码文件夹: {ORIGINAL_DIR}")
        return

    # 1. 读取所有原始文件，建立 "文件名 -> 路径" 的映射
    original_files = {f.name: f for f in ORIGINAL_DIR.glob("*.java")}
    if not original_files:
        print(f"在 {ORIGINAL_DIR} 中找不到任何 .java 文件。")
        return

    print(f"成功加载 {len(original_files)} 个原始文件作为基准。")
    print("开始扫描所有扰动文件夹...")

    rows, collisions = [], []
    
    # 2. 遍历大目录下的所有子文件夹
    for subfolder in BASE_DIR.iterdir():
        # 跳过非文件夹，以及原始文件夹本身
        if not subfolder.is_dir() or subfolder.name == "OC_Original":
            continue
            
        operator_name = extract_operator(subfolder.name)
        print(f"\n 正在处理算子: {operator_name} (文件夹: {subfolder.name})")
        
        # 统计当前算子处理了多少个文件
        processed_count = 0
        
        # 3. 遍历子文件夹里的所有变异后 .java 文件
        for variant_path in subfolder.glob("*.java"):
            file_name = variant_path.name
            
            # 寻找对应的原始代码
            if file_name not in original_files:
                # 避免终端输出刷屏，只提示一次
                if processed_count == 0:
                    print(f" 跳过: 找不到 {file_name} 对应的原始文件")
                continue
                
            original_path = original_files[file_name]
            processed_count += 1
            
            o_ok, o_err = compile_ok(original_path)
            v_ok, v_err = compile_ok(variant_path)
            
            rows.append(dict(program=file_name.replace(".java", ""), 
                             operator=operator_name,
                             orig_ok=o_ok, var_ok=v_ok,
                             orig_err=" | ".join(o_err), var_err=" | ".join(v_err)))

            # 5. B2 撞名检查 (仅当原程序可编译且算子属于 B2 时)
            if operator_name == "B2" and o_ok:
                try:
                    so = set(ID_RE.findall(original_path.read_text(errors='ignore')))
                    sv = set(ID_RE.findall(variant_path.read_text(errors='ignore')))
                    new = sv - so
                    collisions.append(dict(program=file_name.replace(".java", ""),
                                           n_new=len(new), 
                                           n_overlap=len(new & so),
                                           example_overlap=";".join(sorted(new & so)[:5])))
                except Exception as e:
                    pass # 忽略读取错误
        
        print(f"  └─ 成功对比了 {processed_count} 对文件。")

    if not rows:
        print("\n没有生成任何对比结果，请检查文件结构。")
        return

    # 输出明细表
    with open("per_pair.csv", "w", newline="", encoding="utf-8") as f:
        w = csv.DictWriter(f, fieldnames=rows[0].keys())
        w.writeheader()
        w.writerows(rows)
    print("\n详细对比结果已保存至: per_pair.csv")

    # 输出四格汇总表
    print("\n编译结果四格汇总 (original_ok, variant_ok, count):")
    grid = Counter((r["orig_ok"], r["var_ok"]) for r in rows)
    print("original_ok,variant_ok,count")
    for k, v in sorted(grid.items()):
        print(f"{str(k[0]).lower()},{str(k[1]).lower()},{v}")

    # 输出 B2 撞名分析表
    if collisions:
        with open("collision.csv", "w", newline="", encoding="utf-8") as f:
            w = csv.DictWriter(f, fieldnames=collisions[0].keys())
            w.writeheader()
            w.writerows(collisions)
        print("\nB2 撞名分析已保存至: collision2.csv")
    else:
        print("\n没有发现 B2 的撞名情况。")

if __name__ == "__main__":
    main()