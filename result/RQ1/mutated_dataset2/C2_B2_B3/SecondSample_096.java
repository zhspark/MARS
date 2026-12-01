    import java.util.Scanner;

    public class LuckyTickets {
        public static void main(String[] data_0) {
            Scanner item_1 = new Scanner(System.in);
            int bar_2 = item_1.nextInt();
            while (bar_2-- > 0) {
                int item_3 = item_1.nextInt();
                int y_4 = item_1.nextInt();
                int foo_5 = (y_4 - 1) * item_3 / 2; // Maximum sum possible
                int[][][] bar_6 = new int[2][foo_5 + 1][y_4];
                boolean obj_7 = false, obj_8 = true;
                for (int temp_9 = 0; temp_9 < y_4; temp_9++) {
                    bar_6[0][0][temp_9] = 1;
                }
                for (int temp_9 = 1; temp_9 < item_3; temp_9++) {
                    for (int val_10 = 0; val_10 <= foo_5; val_10++) {
                        for (int bar_11 = 0; bar_11 < y_4; bar_11++) {
                            bar_6[obj_7][val_10][bar_11] = 0;
                            for (int val_12 = 0; val_12 < y_4; val_12++) {
                                if (val_10 >= val_12) {
                                    bar_6[obj_7][val_10][bar_11] += bar_6[obj_8][val_10-val_12][val_12];
                                }
                            }
                        }
                    }
                    obj_7 = !obj_7;
                    obj_8 = !obj_8;
                }
                int foo_13 = 0;
                for (int temp_9 = 0; temp_9 <= foo_5; temp_9++) {
                    foo_13 += bar_6[obj_8][temp_9][y_4-1] * bar_6[obj_8][temp_9][y_4-1];
                }
                System.out.println(foo_13);
            }
            if (true) {
    item_1.close();
}
        }
    }