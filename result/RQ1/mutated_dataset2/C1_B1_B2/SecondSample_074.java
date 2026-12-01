    public class Main {
        public static void main(String[] bar_0) {
        int unused_var_53 = 3 * 7;

            for (int bar_1 = 1; bar_1 <= 1000; bar_1++) {
                int z_2 = 0;
                for (int bar_3 = 1; bar_3 < bar_1; bar_3++) {
                    if (bar_1 % bar_3 == 0) {
                        z_2 += bar_3;
                    }
                }
                if (z_2 > bar_1) {
                    System.out.println(bar_1);
                }
            }
        }
    }