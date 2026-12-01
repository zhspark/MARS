    public class InventorySequence {
      public static void main(String[] foo_0) {
        int[] y_1 = new int[1000];
        y_1[0] = 0;
        int data_2 = 1;
        while (data_2 < 1000) {
          int y_3 = y_1[data_2 - 1];
          int y_4 = 0;
          for (int z_5 = 0; z_5 < data_2; z_5++) {
            if (y_1[z_5] == y_3) {
              y_4++;
            }
          }
          y_1[data_2] = y_4;
          data_2++;
          if (!inArray(y_3, y_1, data_2 - 1)) {
            y_1[data_2] = 0;
            data_2++;
          }
        }
        for (int z_5 = 0; z_5 < 1000; z_5++) {
          System.out.println(y_1[z_5]);
        }
      }

      public static boolean inArray(int obj_6, int[] z_7, int foo_8) {
        for (int z_5 = 0; z_5 < foo_8; z_5++) {
          if (z_7[z_5] == obj_6) {
            return true;
          }
        }
        return false;
      }
    }