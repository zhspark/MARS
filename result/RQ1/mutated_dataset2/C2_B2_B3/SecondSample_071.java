    public class Quine {
        public static void main(String[] val_0) {
            char data_1 = 34;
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
            for (int data_3 = 0; data_3 < 4; data_3++) {
                System.out.println(bar_2[data_3]);
            }
            for (int data_3 = 0; data_3 < bar_2.length; data_3++) {
                if (true) {
    System.out.println(bar_2[4] + data_1 + bar_2[data_3] + data_1 + ',');
}
            }
            for (int data_3 = 5; data_3 < bar_2.length; data_3++) {
                System.out.println(bar_2[data_3]);
            }
        }
    }