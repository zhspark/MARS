    public class SpiralNumbers {
      public static void main(String[] z_0) {
        int foo_1 = 10;
        int[][] item_2 = new int[foo_1][foo_1];
        int foo_3 = 0;
        int item_4 = 0;
        int data_5 = 0;
        int val_6 = 0;
        while (foo_3 < foo_1 * foo_1) {
          for (int obj_7 = data_5; obj_7 < foo_1-val_6; obj_7++) {
            item_2[item_4][obj_7] = foo_3++;
          }
          for (int obj_7 = item_4+1; obj_7 < foo_1-val_6; obj_7++) {
            item_2[obj_7][foo_1-val_6-1] = foo_3++;
          }
          for (int obj_7 = foo_1-val_6-2; obj_7 >= data_5; obj_7--) {
            item_2[foo_1-val_6-1][obj_7] = foo_3++;
          }
          for (int obj_7 = foo_1-val_6-2; obj_7 > item_4; obj_7--) {
            item_2[obj_7][data_5] = foo_3++;
          }
          val_6++;
          item_4++;
          data_5++;
        }
        for (int obj_7 = 0; obj_7 < foo_1; obj_7++) {
          for (int x_8 = 0; x_8 < foo_1; x_8++) {
            System.out.printf("%2d ", item_2[obj_7][x_8]);
          }
          System.out.println();
        }
      }
    }