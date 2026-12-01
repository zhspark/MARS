    public class CatalanNumbers {
        public static void main(String[] data_0) {
            for (int z_1 = 0; z_1 <= 99; z_1++) {
                long data_2 = binomial(2*z_1, z_1)/(z_1+1);
                System.out.println(data_2);
            }
        }

        private static long binomial(int z_1, int x_3) {
            if (x_3 > z_1-x_3) {
                x_3 = z_1-x_3;
            }
            long y_4 = 1;
            for (int foo_5 = 1, foo_6 = z_1; foo_5 <= x_3; foo_5++, foo_6--) {
                y_4 = y_4*foo_6/foo_5;
            }
            return y_4;
        }
    }