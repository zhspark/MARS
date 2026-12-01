    import java.util.Scanner;

    public class LuckyTickets {
        public static void main(String[] x_0) {
            Scanner item_1 = new Scanner(System.in);
            int item_2 = item_1.nextInt();
            while (item_2-- > 0) {
                int item_3 = item_1.nextInt();
                int obj_4 = item_1.nextInt();
                int y_5 = (obj_4 - 1) * item_3 / 2; // Maximum sum possible
                int[][][] val_6 = new int[2][y_5 + 1][obj_4];
                boolean temp_7 = false, x_8 = true;
                for (int x_9 = 0; x_9 < obj_4; x_9++) {
                    val_6[0][0][x_9] = 1;
                }
                for (int x_9 = 1; x_9 < item_3; x_9++) {
                    for (int data_10 = 0; data_10 <= y_5; data_10++) {
                        for (int bar_11 = 0; bar_11 < obj_4; bar_11++) {
                            val_6[temp_7][data_10][bar_11] = 0;
                            for (int z_12 = 0; z_12 < obj_4; z_12++) {
                                if (data_10 >= z_12) {
                                    val_6[temp_7][data_10][bar_11] += val_6[x_8][data_10-z_12][z_12];
                                }
                            }
                        }
                    }
                    temp_7 = !temp_7;
                    x_8 = !x_8;
                }
                int obj_13 = 0;
                for (int x_9 = 0; x_9 <= y_5; x_9++) {
                    obj_13 += val_6[x_8][x_9][obj_4-1] * val_6[x_8][x_9][obj_4-1];
                }
                System.out.println(obj_13);
            }
            item_1.close();
        }
    }