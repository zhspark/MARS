    public class PrimeNumbers {
        public static void main(String[] data_0) {
            int x_1 = 0;
            for (int z_2 = 2; z_2 <= 10000; z_2++) {
                boolean y_3 = true;
                for (int y_4 = 2; y_4 <= Math.sqrt(z_2); y_4++) {
                    if (z_2 % y_4 == 0) {
                        y_3 = false;
                        break;
                    }
                }
                if (y_3) {
                    System.out.println(z_2);
                    x_1++;
                }
            }
            System.out.println("Total prime numbers: " + x_1);
        }
    }