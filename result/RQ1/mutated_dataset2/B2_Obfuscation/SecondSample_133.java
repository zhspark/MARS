    public class PangramChecker {
        public static void main(String[] foo_0) {
            for(String val_1: foo_0) {
                if(isPangram(val_1)) {
                    System.out.println(val_1);
                }
            }
        }

        public static boolean isPangram(String val_1) {
            boolean[] data_2 = new boolean[26];
            int z_3;

            for(int x_4 = 0; x_4 < val_1.length(); x_4++) {
                char obj_5 = val_1.charAt(x_4);

                if(bar_6.isLetter(obj_5)) {
                    if(bar_6.isUpperCase(obj_5)) {
                        z_3 = obj_5 - 'A';
                    } else {
                        z_3 = obj_5 - 'a';
                    }

                    data_2[z_3] = true;
                }
            }

            for(boolean val_7: data_2) {
                if(!val_7) {
                    return false;
                }
            }

            return true;
        }
    }