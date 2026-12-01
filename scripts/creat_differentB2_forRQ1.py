import os
import csv
import shutil
import random
from tree_sitter import Language, Parser
import tree_sitter_java as tsjava

class JavaASTMutator:
    def __init__(self):
        self.JAVA_LANGUAGE = Language(tsjava.language())
        self.parser = Parser(self.JAVA_LANGUAGE)
        self.nonsense_words = ["x", "y", "z", "temp", "data", "val", "obj", "item", "foo", "bar"]
        self.unused_counter = 0
        self.java_keywords = {
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const",
            "continue", "default", "do", "double", "else", "enum", "extends", "final", "finally", "float",
            "for", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long",
            "native", "new", "package", "private", "protected", "public", "return", "short", "static",
            "strictfp", "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try",
            "void", "volatile", "while", "true", "false", "null", "String", "System", "Object",
            "Exception", "Thread", "Math", "Integer", "List", "Map", "Set", "Override"
        }

    def _parse(self, source_code: str):
        source_bytes = source_code.encode("utf-8")
        return source_bytes, self.parser.parse(source_bytes)

    def _apply_edits(self, source_bytes: bytes, edits: list) -> str:
        if not edits: return source_bytes.decode("utf-8")
        edits = sorted(edits, key=lambda x: (x[0], x[1]), reverse=True)
        result = source_bytes
        for start, end, replacement_bytes in edits:
            result = result[:start] + replacement_bytes + result[end:]
        return result.decode("utf-8")

    def _traverse_and_collect(self, node, target_types: set, edits: list, action_callback):
        if node.type in target_types:
            action_callback(node, edits)
        for child in node.children:
            self._traverse_and_collect(child, target_types, edits, action_callback)

    def _is_eligible_identifier(self, node, source_bytes):
        orig_name = source_bytes[node.start_byte:node.end_byte].decode("utf-8")
        if orig_name in self.java_keywords: return False
        
        p = node.parent
        while p:
            if p.type in {"import_declaration", "package_declaration", "string_literal"}: return False
            p = p.parent
            
        parent = node.parent
        parent_type = parent.type if parent else ""
        
        # 严禁修改类名、方法名、类型名
        if parent_type in {"class_declaration", "interface_declaration", "enum_declaration", "method_declaration", "constructor_declaration"}: 
            return False
        if parent_type in {"type_identifier", "scoped_type_identifier"}: 
            return False
            
        # 处理方法调用 (obj.method() 中的 method 不能改，但 obj 可以改)
        if parent_type == "method_invocation":
            name_node = parent.child_by_field_name("name")
            if name_node and name_node.start_byte == node.start_byte: return False
            
        # 处理字段访问 (this.field 中的 field 不能改)
        if parent_type == "field_access":
            field_node = parent.child_by_field_name("field")
            if field_node and field_node.start_byte == node.start_byte: return False
            
        return True

    def has_obfuscatable_identifier(self, node, source_bytes):
        found = False
        def check_action(n, _):
            nonlocal found
            if self._is_eligible_identifier(n, source_bytes):
                found = True
        self._traverse_and_collect(node, {"identifier"}, [], check_action)
        return found

    def apply_b2_obfuscation(self, source_code: str, target_node=None) -> str:
        source_bytes, tree = self._parse(source_code)
        edits = []
        identifier_map = {}
        
        def action(node, edits_list):
            if not self._is_eligible_identifier(node, source_bytes):
                return
                
            orig_name = source_bytes[node.start_byte:node.end_byte].decode("utf-8")
            
            # 使用全局一致的 map，确保同一个变量在作用域内全被改掉
            if orig_name not in identifier_map:
                identifier_map[orig_name] = f"{random.choice(self.nonsense_words)}_{len(identifier_map)}"
            new_name = identifier_map[orig_name]
            
            if new_name != orig_name:
                edits_list.append((node.start_byte, node.end_byte, new_name.encode("utf-8")))
              
        start_node = target_node if target_node else tree.root_node
        self._traverse_and_collect(start_node, {"identifier"}, edits, action)
        
        return self._apply_edits(source_bytes, edits) if edits else source_code

# ================= 主程序 =================
INPUT_DIR = "readability_java_samples" 
OUTPUT_DIR = "paired_ablation_dataset"
MANIFEST_CSV = "paired_ablation_manifest.csv"
TARGET_GROUPS = 200

TARGET_CONTEXTS = {
    "if_statement": "If block", "for_statement": "For loop", "while_statement": "While loop",
    "catch_clause": "Catch clause", "method_declaration": "Method body (Linear)"
}

JAVA_LANGUAGE = Language(tsjava.language())
parser = Parser(JAVA_LANGUAGE)

def find_nodes_by_type_with_depth(node, target_type, current_depth, collected_nodes):
    if node.type == target_type:
        collected_nodes.append((node, current_depth))
    for child in node.children:
        find_nodes_by_type_with_depth(child, target_type, current_depth + 1, collected_nodes)

def main():
    if os.path.exists(OUTPUT_DIR): shutil.rmtree(OUTPUT_DIR)
    os.makedirs(OUTPUT_DIR, exist_ok=True)
  
    if not os.path.exists(INPUT_DIR):
        print(f"找不到输入文件夹 {INPUT_DIR}"); return

    files = [f for f in os.listdir(INPUT_DIR) if f.endswith(".java")]
    random.shuffle(files)
  
    mutator = JavaASTMutator()
    manifest_rows = []
    valid_sample_count = 0
  
    for filename in files:
        if valid_sample_count >= TARGET_GROUPS: break
          
        filepath = os.path.join(INPUT_DIR, filename)
        with open(filepath, 'r', encoding='utf-8', errors='ignore') as f:
            source_code = f.read()
      
        source_bytes = source_code.encode('utf-8')
        tree = parser.parse(source_bytes)
      
        all_nodes = []
        for target_type in TARGET_CONTEXTS.keys():
            nodes_info = []
            find_nodes_by_type_with_depth(tree.root_node, target_type, 0, nodes_info)
            for node, depth in nodes_info:
                line_count = node.end_point[0] - node.start_point[0] + 1
                
                # 🌟 关键提速：预检！如果连参数/局部变量都没有，直接抛弃
                if mutator.has_obfuscatable_identifier(node, source_bytes):
                    all_nodes.append((node, depth, line_count, target_type))
      
        if len(all_nodes) < 3: continue
          
        # 严格按行数排序，三等分
        all_nodes.sort(key=lambda x: x[2]) 
        n = len(all_nodes)
        third = n // 3
      
        low_candidates = all_nodes[:third]
        med_candidates = all_nodes[third:2*third]
        high_candidates = all_nodes[2*third:]
      
        # 严谨保障：如果清洗后有任何一组为空，放弃该文件
        if not low_candidates or not med_candidates or not high_candidates:
            continue

        random.shuffle(low_candidates)
        random.shuffle(med_candidates)
        random.shuffle(high_candidates)
      
        sample_variants = {}
        success = True
      
        # 强制三组都执行 B2
        for comp, candidates in [("Low", low_candidates), ("Medium", med_candidates), ("High", high_candidates)]:
            found_variant = False
            for cand in candidates:
                node, depth, line_count, t_type = cand
              
                mutated_code = mutator.apply_b2_obfuscation(source_code, node)
              
                if mutated_code and mutated_code != source_code:
                    sample_variants[comp] = {
                        "code": mutated_code, 
                        "mutation_type": "B2", 
                        "context": t_type, 
                        "depth": depth, 
                        "lines": line_count, 
                        "original": filename
                    }
                    found_variant = True
                    break 
            if not found_variant:
                success = False
                break 
              
        if success:
            valid_sample_count += 1
            sample_id = f"Sample_{valid_sample_count:03d}"
            base_out_name = f"{sample_id}.java" 

            orig_dir = os.path.join(OUTPUT_DIR, "Original")
            os.makedirs(orig_dir, exist_ok=True)
            with open(os.path.join(orig_dir, base_out_name), 'w', encoding='utf-8') as f:
                f.write(source_code)
            manifest_rows.append({"sample_id": sample_id, "file": os.path.join("Original", base_out_name), "original": filename, "mutation": "None", "context": "Whole File", "depth": 0, "lines": len(source_code.splitlines()), "complexity": "Original"})

            for comp in ["Low", "Medium", "High"]:
                data = sample_variants[comp]
                context_dir = os.path.join(OUTPUT_DIR, comp)
                os.makedirs(context_dir, exist_ok=True)
                with open(os.path.join(context_dir, base_out_name), 'w', encoding='utf-8') as f:
                    f.write(data['code'])
                manifest_rows.append({"sample_id": sample_id, "file": os.path.join(comp, base_out_name), "original": data['original'], "mutation": "B2", "context": data['context'], "depth": data['depth'], "lines": data['lines'], "complexity": comp})
          
            if valid_sample_count % 10 == 0: print(f"  已生成 {valid_sample_count} 组...")

    with open(MANIFEST_CSV, 'w', newline='', encoding='utf-8') as f:
        writer = csv.DictWriter(f, fieldnames=["sample_id", "file", "original", "mutation", "context", "depth", "lines", "complexity"])
        writer.writeheader()
        writer.writerows(manifest_rows)
      
    print(f"\n执行完毕！共生成 {valid_sample_count} 组。")

if __name__ == "__main__":
    main()