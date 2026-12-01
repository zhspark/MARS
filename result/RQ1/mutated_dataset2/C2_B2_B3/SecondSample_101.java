    public class SpiralNumbers {
      public static void main(String[] data_0) {
        int data_1 = 10;
        int[][] y_2 = new int[data_1][data_1];
        int temp_3 = 0;
        int val_4 = 0;
        int z_5 = 0;
        int data_6 = 0;
        while (temp_3 < data_1 * data_1) {
          for (int x_7 = z_5; x_7 < data_1-data_6; x_7++) {
            y_2[val_4][x_7] = temp_3++;
          }
          for (int x_7 = val_4+1; x_7 < data_1-data_6; x_7++) {
            y_2[x_7][data_1-data_6-1] = temp_3++;
          }
          for (int x_7 = data_1-data_6-2; x_7 >= z_5; x_7--) {
            y_2[data_1-data_6-1][x_7] = temp_3++;
          }
          for (int x_7 = data_1-data_6-2; x_7 > val_4; x_7--) {
            if (true) {
    y_2[x_7][z_5] = temp_3++;
}
          }
          data_6++;
          val_4++;
          z_5++;
        }
        for (int x_7 = 0; x_7 < data_1; x_7++) {
          for (int item_8 = 0; item_8 < data_1; item_8++) {
            System.out.printf("%2d ", y_2[x_7][item_8]);
          }
          System.out.println();
        }
      }
    }