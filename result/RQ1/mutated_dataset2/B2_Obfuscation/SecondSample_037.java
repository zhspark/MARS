    public class SpiralGrid {
        public static void main(String[] item_0) {
            int[][] bar_1 = new int[10][10];
            int x_2 = 0;
            int y_3 = 0;
            int y_4 = 0;
            int x_5 = 0;
            int obj_6 = bar_1.length - 1;
            int item_7 = 0;
            int z_8 = bar_1[0].length - 1;
            while (x_2 < 100) {
                while (y_4 <= z_8 && bar_1[y_3][y_4] == 0) {
                    bar_1[y_3][y_4] = x_2++;
                    y_4++;
                }
                y_4--;
                y_3++;
                while (y_3 <= obj_6 && bar_1[y_3][y_4] == 0) {
                    bar_1[y_3][y_4] = x_2++;
                    y_3++;
                }
                y_3--;
                y_4--;
                while (y_4 >= item_7 && bar_1[y_3][y_4] == 0) {
                    bar_1[y_3][y_4] = x_2++;
                    y_4--;
                }
                y_4++;
                y_3--;
                while (y_3 >= x_5 && bar_1[y_3][y_4] == 0) {
                    bar_1[y_3][y_4] = x_2++;
                    y_3--;
                }
                y_3++;
                y_4++;
                if (y_4 > z_8) {
                    x_5++;
                    y_4--;
                }
                if (y_3 > obj_6) {
                    z_8--;
                    y_3--;
                }
                if (y_4 < item_7) {
                    obj_6--;
                    y_4++;
                }
                if (y_3 < x_5) {
                    item_7++;
                    y_3++;
                }
            }
            for (int obj_9 = 0; obj_9 < bar_1.length; obj_9++) {
                for (int obj_10 = 0; obj_10 < bar_1[obj_9].length; obj_10++) {
                    System.out.printf("%3d ", bar_1[obj_9][obj_10]);
                }
                System.out.println();
            }
        }
    }