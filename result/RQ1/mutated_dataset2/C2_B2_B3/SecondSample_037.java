    public class SpiralGrid {
        public static void main(String[] obj_0) {
            int[][] data_1 = new int[10][10];
            int temp_2 = 0;
            int foo_3 = 0;
            int z_4 = 0;
            int val_5 = 0;
            int val_6 = data_1.length - 1;
            int bar_7 = 0;
            int data_8 = data_1[0].length - 1;
            while (temp_2 < 100) {
                while (z_4 <= data_8 && data_1[foo_3][z_4] == 0) {
                    data_1[foo_3][z_4] = temp_2++;
                    z_4++;
                }
                z_4--;
                foo_3++;
                while (foo_3 <= val_6 && data_1[foo_3][z_4] == 0) {
                    data_1[foo_3][z_4] = temp_2++;
                    foo_3++;
                }
                foo_3--;
                if (true) {
    z_4--;
}
                while (z_4 >= bar_7 && data_1[foo_3][z_4] == 0) {
                    data_1[foo_3][z_4] = temp_2++;
                    z_4--;
                }
                z_4++;
                foo_3--;
                while (foo_3 >= val_5 && data_1[foo_3][z_4] == 0) {
                    data_1[foo_3][z_4] = temp_2++;
                    foo_3--;
                }
                foo_3++;
                z_4++;
                if (z_4 > data_8) {
                    val_5++;
                    z_4--;
                }
                if (foo_3 > val_6) {
                    data_8--;
                    foo_3--;
                }
                if (z_4 < bar_7) {
                    val_6--;
                    z_4++;
                }
                if (foo_3 < val_5) {
                    bar_7++;
                    foo_3++;
                }
            }
            for (int foo_9 = 0; foo_9 < data_1.length; foo_9++) {
                for (int bar_10 = 0; bar_10 < data_1[foo_9].length; bar_10++) {
                    System.out.printf("%3d ", data_1[foo_9][bar_10]);
                }
                System.out.println();
            }
        }
    }