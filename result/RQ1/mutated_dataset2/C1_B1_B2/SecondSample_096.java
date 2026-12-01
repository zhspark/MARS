    import java.util.Scanner;

    public class LuckyTickets {
        public static void main(String[] bar_0) {
        int unused_var_104 = 3 * 7;

            Scanner z_1 = new Scanner(System.in);
            int x_2 = z_1.nextInt();
            while (x_2-- > 0) {
                int x_3 = z_1.nextInt();
                int temp_4 = z_1.nextInt();
                int z_5 = (temp_4 - 1) * x_3 / 2; // Maximum sum possible
                int[][][] temp_6 = new int[2][z_5 + 1][temp_4];
                boolean temp_7 = false, val_8 = true;
                for (int item_9 = 0; item_9 < temp_4; item_9++) {
                    temp_6[0][0][item_9] = 1;
                }
                for (int item_9 = 1; item_9 < x_3; item_9++) {
                    for (int x_10 = 0; x_10 <= z_5; x_10++) {
                        for (int y_11 = 0; y_11 < temp_4; y_11++) {
                            temp_6[temp_7][x_10][y_11] = 0;
                            for (int x_12 = 0; x_12 < temp_4; x_12++) {
                                if (x_10 >= x_12) {
                                    temp_6[temp_7][x_10][y_11] += temp_6[val_8][x_10-x_12][x_12];
                                }
                            }
                        }
                    }
                    temp_7 = !temp_7;
                    val_8 = !val_8;
                }
                int item_13 = 0;
                for (int item_9 = 0; item_9 <= z_5; item_9++) {
                    item_13 += temp_6[val_8][item_9][temp_4-1] * temp_6[val_8][item_9][temp_4-1];
                }
                System.out.println(item_13);
            }
            z_1.close();
        }
    }