    public class Quine {
        public static void main(String[] data_0) {
        int unused_var_386 = 3 * 7;

            char foo_1 = 34;
            String[] bar_2 = {
                "public class Quine {",
                "    public static void main(String[] args) {",
                "        char q = 34;",
                "        String[] lines = {",
                "        };",
                "        for (int i = 0; i < 4; i++) {",
                "            System.out.println(lines[i]);",
                "        }",
                "        for (int i = 0; i < lines.length; i++) {",
                "            System.out.println(lines[4] + q + lines[i] + q + ',');",
                "        }",
                "        for (int i = 5; i < lines.length; i++) {",
                "            System.out.println(lines[i]);",
                "        }",
                "    }",
                "}",
            };
            for (int x_3 = 0; x_3 < 4; x_3++) {
                System.out.println(bar_2[x_3]);
            }
            for (int x_3 = 0; x_3 < bar_2.length; x_3++) {
                System.out.println(bar_2[4] + foo_1 + bar_2[x_3] + foo_1 + ',');
            }
            for (int x_3 = 5; x_3 < bar_2.length; x_3++) {
                System.out.println(bar_2[x_3]);
            }
        }
    }