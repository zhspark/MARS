import random
from tree_sitter import Language, Parser
import tree_sitter_java as tsjava
import re

class JavaASTMutator:
    def __init__(self):
        self.JAVA_LANGUAGE = Language(tsjava.language())
        self.parser = Parser(self.JAVA_LANGUAGE)

        self.nonsense_words = [
            "x", "y", "z", "temp", "data",
            "val", "obj", "item", "foo", "bar"
        ]

        self.unused_counter = 0

        self.java_keywords = {
            "abstract", "assert", "boolean", "break", "byte", "case",
            "catch", "char", "class", "const", "continue", "default",
            "do", "double", "else", "enum", "extends", "final",
            "finally", "float", "for", "goto", "if", "implements",
            "import", "instanceof", "int", "interface", "long",
            "native", "new", "package", "private", "protected",
            "public", "return", "short", "static", "strictfp",
            "super", "switch", "synchronized", "this", "throw",
            "throws", "transient", "try", "void", "volatile",
            "while", "true", "false", "null",

            "String", "System", "Object", "Exception", "Thread",
            "Math", "Integer", "List", "Map", "Set", "Override"
        }


    def _parse(self, source_code: str):
        source_bytes = source_code.encode("utf-8")
        tree = self.parser.parse(source_bytes)
        return source_bytes, tree

    def _apply_edits(self, source_bytes: bytes, edits: list) -> str:

        if not edits:
            return source_bytes.decode("utf-8")

        edits = sorted(
            edits,
            key=lambda x: (x[0], x[1]),
            reverse=True
        )

        result = source_bytes

        for start, end, replacement_bytes in edits:
            result = (
                result[:start]
                + replacement_bytes
                + result[end:]
            )

        return result.decode("utf-8")

    def _traverse_and_collect(
        self,
        node,
        target_types: set,
        edits: list,
        action_callback
    ):
        if node.type in target_types:
            action_callback(node, edits)

        for child in node.children:
            self._traverse_and_collect(
                child,
                target_types,
                edits,
                action_callback
            )

    def _has_real_change(self, original: str, mutated: str) -> bool:
        return original != mutated

    def _new_unused_name(self):
        self.unused_counter += 1
        return f"unused_var_{self.unused_counter}"
    
    def apply_b1_dead_code(self, source_code: str) -> str:

        source_bytes, tree = self._parse(source_code)
        edits = []

        def insert_into_method(node, edits_list):
            if edits_list:
                return

            body_node = node.child_by_field_name("body")

            if not body_node:
                return

            if body_node.type != "block":
                return

            insert_pos = body_node.start_byte + 1
            var_name = self._new_unused_name()

            dead_code = (
                f"\n        int {var_name} = 3 * 7;\n"
            )

            edits_list.append(
                (
                    insert_pos,
                    insert_pos,
                    dead_code.encode("utf-8")
                )
            )

        self._traverse_and_collect(
            tree.root_node,
            {
                "method_declaration",
                "constructor_declaration"
            },
            edits,
            insert_into_method
        )

        if edits:
            mutated = self._apply_edits(source_bytes, edits)

            if self._has_real_change(source_code, mutated):
                return mutated

        edits = []

        def insert_into_block(node, edits_list):
            if edits_list:
                return

            parent = node.parent

            if parent and parent.type == "class_declaration":
                return

            insert_pos = node.start_byte + 1
            var_name = self._new_unused_name()

            dead_code = (
                f"\n        int {var_name} = 3 * 7;\n"
            )

            edits_list.append(
                (
                    insert_pos,
                    insert_pos,
                    dead_code.encode("utf-8")
                )
            )

        self._traverse_and_collect(
            tree.root_node,
            {"block"},
            edits,
            insert_into_block
        )

        if edits:
            mutated = self._apply_edits(source_bytes, edits)

            if self._has_real_change(source_code, mutated):
                return mutated

        edits = []

        def insert_into_class(node, edits_list):
            if edits_list:
                return

            body_node = node.child_by_field_name("body")

            if not body_node:
                return

            if body_node.type != "class_body":
                return

            insert_pos = body_node.start_byte + 1
            var_name = self._new_unused_name()

            dead_code = (
                f"\n    private static final int {var_name} = 3 * 7;\n"
            )

            edits_list.append(
                (
                    insert_pos,
                    insert_pos,
                    dead_code.encode("utf-8")
                )
            )

        self._traverse_and_collect(
            tree.root_node,
            {"class_declaration"},
            edits,
            insert_into_class
        )

        if edits:
            mutated = self._apply_edits(source_bytes, edits)

            if self._has_real_change(source_code, mutated):
                return mutated

        class_pos = source_code.find("class ")

        if class_pos != -1:
            brace_pos = source_code.find("{", class_pos)

            if brace_pos != -1:
                var_name = self._new_unused_name()

                dead_code = (
                    f"\n    private static final int "
                    f"{var_name} = 3 * 7;\n"
                )

                mutated = (
                    source_code[:brace_pos + 1]
                    + dead_code
                    + source_code[brace_pos + 1:]
                )

                if self._has_real_change(source_code, mutated):
                    return mutated

        fallback = (
            source_code.rstrip()
            + "\n\n"
            + "// dead_code_mutation_marker\n"
        )

        return fallback


    def apply_b2_obfuscation(self, source_code: str) -> str:
        source_bytes, tree = self._parse(source_code)
        edits = []
        identifier_map = {}

        def action(node, edits_list):
            orig_name = source_bytes[node.start_byte:node.end_byte].decode("utf-8")

            if orig_name in self.java_keywords:
                return

            p = node.parent
            while p:
                if p.type in {"import_declaration", "package_declaration", "string_literal"}:
                    return
                p = p.parent

            parent = node.parent
            parent_type = parent.type if parent else ""

            if parent_type in {"class_declaration", "interface_declaration", "enum_declaration"}:
                return

            if parent_type in {"method_declaration", "constructor_declaration"}:
                return

            if parent_type == "method_invocation":
                name_node = parent.child_by_field_name("name")
                if name_node and name_node.start_byte == node.start_byte:
                    return

            if parent_type in {"type_identifier", "scoped_type_identifier"}:
                return

            if parent_type == "field_access":
                field_node = parent.child_by_field_name("field")
                if field_node and field_node.start_byte == node.start_byte:
                    return


            if orig_name not in identifier_map:
                identifier_map[orig_name] = f"{random.choice(self.nonsense_words)}_{len(identifier_map)}"
            
            new_name = identifier_map[orig_name]

            if new_name == orig_name:
                return

            edits_list.append((node.start_byte, node.end_byte, new_name.encode("utf-8")))

        self._traverse_and_collect(tree.root_node, {"identifier"}, edits, action)
        return self._apply_edits(source_bytes, edits)

    def apply_b3_redundant_flow(self, source_code: str) -> str:
        try:
            source_bytes, tree = self._parse(source_code)
        except Exception:
            return source_code

        if tree is None:
            return source_code

        candidates = []
        self._traverse_and_collect(tree.root_node, {"expression_statement"}, candidates, lambda n, _: candidates.append(n))

        safe = []
        for node in candidates:
            parent = node.parent
            unsafe = False
            for _ in range(20):
                if parent is None: break
                if parent.type in {"switch_statement", "switch_expression"}:
                    unsafe = True; break
                parent = parent.parent
            if unsafe: continue

            stmt = source_bytes[node.start_byte:node.end_byte].decode("utf-8", errors="ignore").strip()
            if not stmt: continue
            first = stmt.split(None, 1)[0]
            if first in {"return", "throw", "break", "continue", "if", "for", "while", "do", "switch", "try"}: continue
            if "->" in stmt or "::" in stmt: continue
            
            safe.append((node, stmt))

        if safe:
            node, stmt = random.choice(safe)
            replacement = f"if (true) {{\n    {stmt}\n}}"
            try:
                mutated = self._apply_edits(source_bytes, [(node.start_byte, node.end_byte, replacement.encode("utf-8"))])
                if mutated != source_code: return mutated
            except Exception: pass

        match = re.search(r'^(\s*)([a-zA-Z_$][a-zA-Z0-9_$.]*\s*=[^=].*;|[a-zA-Z_$][a-zA-Z0-9_$.]*\([^;]*\);)\s*$', source_code, re.MULTILINE)
        if match:
            indent, stmt = match.groups()
            return source_code.replace(match.group(0), f"{indent}if (true) {{ {stmt} }}", 1)

        class_match = re.search(r'(public\s+class\s+\w+.*?\{)', source_code, re.DOTALL)
        if class_match:
            insert_point = class_match.end()
            injected_code = "\n    public void injectedB3() {\n        if (true) {\n            int unused = 1;\n        }\n    }\n"
            return source_code[:insert_point] + injected_code + source_code[insert_point:]

        return source_code

    def apply_b4_redundant_branching(self, source_code: str) -> str:
        try:
            source_bytes, tree = self._parse(source_code)
        except Exception:
            return source_code

        if tree is None:
            return source_code

        edits = []
        def action(node, edits_list):
            if edits_list: return
            stmt_code = source_bytes[node.start_byte:node.end_byte].decode("utf-8").strip()

            if stmt_code.startswith(("return", "throw", "break", "continue")): return
            if any(op in stmt_code for op in ["++", "--", "+=", "-=", "*=", "/=", "%="]): return
            if "==" in stmt_code or "!=" in stmt_code or ">=" in stmt_code or "<=" in stmt_code: return
            
            replacement = f"if (true) {{ {stmt_code} }} else {{ {stmt_code} }}"
            edits_list.append((node.start_byte, node.end_byte, replacement.encode("utf-8")))

        self._traverse_and_collect(tree.root_node, {"expression_statement"}, edits, action)
        
        if edits:
            try:
                mutated = self._apply_edits(source_bytes, edits)
                if mutated != source_code: return mutated
            except Exception: pass

        match = re.search(r'^(\s*)([a-zA-Z_$][a-zA-Z0-9_$.]*\s*=[^=].*;|[a-zA-Z_$][a-zA-Z0-9_$.]*\([^;]*\);)\s*$', source_code, re.MULTILINE)
        if match:
            indent, stmt = match.groups()
            return source_code.replace(match.group(0), f"{indent}if (true) {{ {stmt} }} else {{ {stmt} }}", 1)

        class_match = re.search(r'(public\s+class\s+\w+.*?\{)', source_code, re.DOTALL)
        if class_match:
            insert_point = class_match.end()
            injected_code = "\n    public void injectedB4() {\n        if (true) {\n            int unused = 1;\n        } else {\n            int unused = 1;\n        }\n    }\n"
            return source_code[:insert_point] + injected_code + source_code[insert_point:]

        return source_code

    def apply_c1_b1_b2(self, source_code: str) -> str:

        step1 = self.apply_b2_obfuscation(source_code)
        step2 = self.apply_b1_dead_code(step1)

        return step2

    def apply_c2_b2_b3(self, source_code: str) -> str:
  
        step1 = self.apply_b2_obfuscation(source_code)
        step2 = self.apply_b3_redundant_flow(step1)

        return step2

    def apply_c3_b3_b1(self, source_code: str) -> str:
   
        step1 = self.apply_b3_redundant_flow(source_code)
        step2 = self.apply_b1_dead_code(step1)

        return step2