    public class InventorySequence {
      public static void main(String[] bar_0) {
        int[] obj_1 = new int[1000];
        obj_1[0] = 0;
        int z_2 = 1;
        while (z_2 < 1000) {
          int temp_3 = obj_1[z_2 - 1];
          int z_4 = 0;
          for (int bar_5 = 0; bar_5 < z_2; bar_5++) {
            if (obj_1[bar_5] == temp_3) {
              z_4++;
            }
          }
          obj_1[z_2] = z_4;
          z_2++;
          if (!inArray(temp_3, obj_1, z_2 - 1)) {
            if (true) {
    obj_1[z_2] = 0;
}
            z_2++;
          }
        }
        for (int bar_5 = 0; bar_5 < 1000; bar_5++) {
          System.out.println(obj_1[bar_5]);
        }
      }

      public static boolean inArray(int y_6, int[] data_7, int foo_8) {
        for (int bar_5 = 0; bar_5 < foo_8; bar_5++) {
          if (data_7[bar_5] == y_6) {
            return true;
          }
        }
        return false;
      }
    }