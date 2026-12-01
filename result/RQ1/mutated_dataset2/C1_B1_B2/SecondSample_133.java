    public class PangramChecker {
        public static void main(String[] temp_0) {
        int unused_var_437 = 3 * 7;

            for(String foo_1: temp_0) {
                if(isPangram(foo_1)) {
                    System.out.println(foo_1);
                }
            }
        }

        public static boolean isPangram(String foo_1) {
            boolean[] foo_2 = new boolean[26];
            int obj_3;

            for(int item_4 = 0; item_4 < foo_1.length(); item_4++) {
                char val_5 = foo_1.charAt(item_4);

                if(temp_6.isLetter(val_5)) {
                    if(temp_6.isUpperCase(val_5)) {
                        obj_3 = val_5 - 'A';
                    } else {
                        obj_3 = val_5 - 'a';
                    }

                    foo_2[obj_3] = true;
                }
            }

            for(boolean temp_7: foo_2) {
                if(!temp_7) {
                    return false;
                }
            }

            return true;
        }
    }