    public class Quine {   
        public static void main(String[] args) {   
            char q = 34;   
            String[] lines = {   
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
            for (int i = 0; i < 4; i++) {   
                System.out.println(lines[i]);   
            }   
            for (int i = 0; i < lines.length; i++) {   
                System.out.println(lines[4] + q + lines[i] + q + ',');   
            }   
            for (int i = 5; i < lines.length; i++) {   
                System.out.println(lines[i]);   
            }   
        }   
    }   


