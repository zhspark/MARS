    public class Quine {
        public static void main(String[] obj_0) {
            char item_1 = 34;
            String[] data_2 = {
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
            for (int bar_3 = 0; bar_3 < 4; bar_3++) {
                System.out.println(data_2[bar_3]);
            }
            for (int bar_3 = 0; bar_3 < data_2.length; bar_3++) {
                System.out.println(data_2[4] + item_1 + data_2[bar_3] + item_1 + ',');
            }
            for (int bar_3 = 5; bar_3 < data_2.length; bar_3++) {
                System.out.println(data_2[bar_3]);
            }
        }
    }