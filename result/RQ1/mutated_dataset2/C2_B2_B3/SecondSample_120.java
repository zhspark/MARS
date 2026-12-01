    public class LuckyNumbers {
        public static void main(String[] item_0) {
            int[] z_1 = new int[1000];
            //initialize array with odd numbers
            for (int x_2 = 0, bar_3 = 1; x_2 < z_1.length; x_2++, bar_3 += 2) {
                z_1[x_2] = bar_3;
            }
            //sieve process
            for (int obj_4 = 2; obj_4 <= 1000; obj_4++) {
                int temp_5 = 0;
                for (int x_2 = 0, z_6 = 1; x_2 < z_1.length; x_2++) {
                    if (z_6 == obj_4) {
                        z_6 = 1;
                    } else {
                        z_1[temp_5++] = z_1[x_2];
                        z_6++;
                    }
                }
            }
            //print first 1000 terms
            for (int x_2 = 0; x_2 < z_1.length; x_2++) {
                if (true) {
    System.out.print(z_1[x_2] + " ");
}
            }
        }
    }