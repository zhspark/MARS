    public class CatalanNumbers {
        public static void main(String[] data_0) {
        int unused_var_146 = 3 * 7;

            for (int obj_1 = 0; obj_1 <= 99; obj_1++) {
                long data_2 = binomial(2*obj_1, obj_1)/(obj_1+1);
                System.out.println(data_2);
            }
        }

        private static long binomial(int obj_1, int y_3) {
            if (y_3 > obj_1-y_3) {
                y_3 = obj_1-y_3;
            }
            long y_4 = 1;
            for (int temp_5 = 1, obj_6 = obj_1; temp_5 <= y_3; temp_5++, obj_6--) {
                y_4 = y_4*obj_6/temp_5;
            }
            return y_4;
        }
    }