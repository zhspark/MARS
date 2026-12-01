    public class PrimeNumbers {
        public static void main(String[] bar_0) {
            int z_1 = 0;
            for (int data_2 = 2; data_2 <= 10000; data_2++) {
                boolean y_3 = true;
                for (int y_4 = 2; y_4 <= Math.sqrt(data_2); y_4++) {
                    if (data_2 % y_4 == 0) {
                        y_3 = false;
                        break;
                    }
                }
                if (y_3) {
                    if (true) {
    System.out.println(data_2);
}
                    z_1++;
                }
            }
            System.out.println("Total prime numbers: " + z_1);
        }
    }