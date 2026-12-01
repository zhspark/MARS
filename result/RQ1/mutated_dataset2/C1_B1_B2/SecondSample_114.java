    public class CollatzConjecture {
        public static void main(String[] foo_0) {
        int unused_var_329 = 3 * 7;

            for (int bar_1 = 1; bar_1 <= 1000; bar_1++) {
                int bar_2 = bar_1;
                int data_3 = 0;
                while (bar_2 != 1) {
                    if (bar_2 % 2 == 0) {
                        bar_2 /= 2;
                    } else {
                        bar_2 = bar_2 * 3 + 1;
                    }
                    data_3++;
                }
                System.out.println(data_3);
            }
        }
    }