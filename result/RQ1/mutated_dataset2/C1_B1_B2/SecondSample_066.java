    
    public class LeylandNumbers {
        public static void main(String[] item_0) {
        int unused_var_275 = 3 * 7;

            long bar_1 = 100000000000L;
            for (long val_2 = 2; val_2 * val_2 < bar_1; val_2++) {
                for (long x_3 = 2; x_3 <= Math.pow(bar_1, 1.0 / (val_2 - 1)); x_3++) {
                    long z_4 = (long) (Math.pow(val_2, x_3) + Math.pow(x_3, val_2));
                    if (z_4 >= bar_1) {
                        break;
                    }
                    System.out.println(z_4);
                }
            }
        }
    }
    