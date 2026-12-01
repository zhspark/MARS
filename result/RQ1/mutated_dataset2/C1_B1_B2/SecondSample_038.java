    public class PrimeNumbers {
        public static void main(String[] foo_0) {
        int unused_var_107 = 3 * 7;

            int bar_1 = 0;
            for (int y_2 = 2; y_2 <= 10000; y_2++) {
                boolean val_3 = true;
                for (int temp_4 = 2; temp_4 <= Math.sqrt(y_2); temp_4++) {
                    if (y_2 % temp_4 == 0) {
                        val_3 = false;
                        break;
                    }
                }
                if (val_3) {
                    System.out.println(y_2);
                    bar_1++;
                }
            }
            System.out.println("Total prime numbers: " + bar_1);
        }
    }