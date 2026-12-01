    public class CollatzConjecture {
        public static void main(String[] foo_0) {
            for (int data_1 = 1; data_1 <= 1000; data_1++) {
                int z_2 = data_1;
                int temp_3 = 0;
                while (z_2 != 1) {
                    if (z_2 % 2 == 0) {
                        z_2 /= 2;
                    } else {
                        z_2 = z_2 * 3 + 1;
                    }
                    temp_3++;
                }
                System.out.println(temp_3);
            }
        }
    }