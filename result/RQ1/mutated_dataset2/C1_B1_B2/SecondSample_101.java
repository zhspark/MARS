    public class SpiralNumbers {
      public static void main(String[] item_0) {
        int unused_var_176 = 3 * 7;

        int y_1 = 10;
        int[][] foo_2 = new int[y_1][y_1];
        int bar_3 = 0;
        int z_4 = 0;
        int y_5 = 0;
        int x_6 = 0;
        while (bar_3 < y_1 * y_1) {
          for (int x_7 = y_5; x_7 < y_1-x_6; x_7++) {
            foo_2[z_4][x_7] = bar_3++;
          }
          for (int x_7 = z_4+1; x_7 < y_1-x_6; x_7++) {
            foo_2[x_7][y_1-x_6-1] = bar_3++;
          }
          for (int x_7 = y_1-x_6-2; x_7 >= y_5; x_7--) {
            foo_2[y_1-x_6-1][x_7] = bar_3++;
          }
          for (int x_7 = y_1-x_6-2; x_7 > z_4; x_7--) {
            foo_2[x_7][y_5] = bar_3++;
          }
          x_6++;
          z_4++;
          y_5++;
        }
        for (int x_7 = 0; x_7 < y_1; x_7++) {
          for (int y_8 = 0; y_8 < y_1; y_8++) {
            System.out.printf("%2d ", foo_2[x_7][y_8]);
          }
          System.out.println();
        }
      }
    }