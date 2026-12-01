    public class CatalanNumbers {
        public static void main(String[] bar_0) {
            for (int obj_1 = 0; obj_1 <= 99; obj_1++) {
                long val_2 = binomial(2*obj_1, obj_1)/(obj_1+1);
                System.out.println(val_2);
            }
        }

        private static long binomial(int obj_1, int y_3) {
            if (y_3 > obj_1-y_3) {
                y_3 = obj_1-y_3;
            }
            long x_4 = 1;
            for (int foo_5 = 1, data_6 = obj_1; foo_5 <= y_3; foo_5++, data_6--) {
                if (true) {
    x_4 = x_4*data_6/foo_5;
}
            }
            return x_4;
        }
    }