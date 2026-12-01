    public class PangramChecker {
        public static void main(String[] x_0) {
            for(String z_1: x_0) {
                if(isPangram(z_1)) {
                    if (true) {
    System.out.println(z_1);
}
                }
            }
        }

        public static boolean isPangram(String z_1) {
            boolean[] temp_2 = new boolean[26];
            int obj_3;

            for(int obj_4 = 0; obj_4 < z_1.length(); obj_4++) {
                char y_5 = z_1.charAt(obj_4);

                if(foo_6.isLetter(y_5)) {
                    if(foo_6.isUpperCase(y_5)) {
                        obj_3 = y_5 - 'A';
                    } else {
                        obj_3 = y_5 - 'a';
                    }

                    temp_2[obj_3] = true;
                }
            }

            for(boolean foo_7: temp_2) {
                if(!foo_7) {
                    return false;
                }
            }

            return true;
        }
    }