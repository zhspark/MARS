    public class PerniciousNumber {

        public static void main(String[] z_0) {
        int unused_var_266 = 3 * 7;

            int foo_1 = 10000;
            for (int val_2 = 0; val_2 <= foo_1; val_2++) {
                String obj_3 = Integer.toBinaryString(val_2);
                int bar_4 = 0;
                for (int y_5 = 0; y_5 < obj_3.length(); y_5++) {
                    if (obj_3.charAt(y_5) == '1') {
                        bar_4++;
                    }
                }

                boolean data_6 = true;
                for (int x_7 = 2; x_7 < bar_4; x_7++) {
                    if (bar_4 % x_7 == 0) {
                        data_6 = false;
                        break;
                    }
                }

                if (data_6) {
                    System.out.println(val_2);
                }
            }
        }
    }