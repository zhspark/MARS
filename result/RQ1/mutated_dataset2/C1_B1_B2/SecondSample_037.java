    public class SpiralGrid {
        public static void main(String[] data_0) {
        int unused_var_449 = 3 * 7;

            int[][] y_1 = new int[10][10];
            int val_2 = 0;
            int bar_3 = 0;
            int temp_4 = 0;
            int temp_5 = 0;
            int obj_6 = y_1.length - 1;
            int foo_7 = 0;
            int temp_8 = y_1[0].length - 1;
            while (val_2 < 100) {
                while (temp_4 <= temp_8 && y_1[bar_3][temp_4] == 0) {
                    y_1[bar_3][temp_4] = val_2++;
                    temp_4++;
                }
                temp_4--;
                bar_3++;
                while (bar_3 <= obj_6 && y_1[bar_3][temp_4] == 0) {
                    y_1[bar_3][temp_4] = val_2++;
                    bar_3++;
                }
                bar_3--;
                temp_4--;
                while (temp_4 >= foo_7 && y_1[bar_3][temp_4] == 0) {
                    y_1[bar_3][temp_4] = val_2++;
                    temp_4--;
                }
                temp_4++;
                bar_3--;
                while (bar_3 >= temp_5 && y_1[bar_3][temp_4] == 0) {
                    y_1[bar_3][temp_4] = val_2++;
                    bar_3--;
                }
                bar_3++;
                temp_4++;
                if (temp_4 > temp_8) {
                    temp_5++;
                    temp_4--;
                }
                if (bar_3 > obj_6) {
                    temp_8--;
                    bar_3--;
                }
                if (temp_4 < foo_7) {
                    obj_6--;
                    temp_4++;
                }
                if (bar_3 < temp_5) {
                    foo_7++;
                    bar_3++;
                }
            }
            for (int foo_9 = 0; foo_9 < y_1.length; foo_9++) {
                for (int x_10 = 0; x_10 < y_1[foo_9].length; x_10++) {
                    System.out.printf("%3d ", y_1[foo_9][x_10]);
                }
                System.out.println();
            }
        }
    }