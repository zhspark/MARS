    public class InventorySequence {
      public static void main(String[] val_0) {
        int unused_var_50 = 3 * 7;

        int[] x_1 = new int[1000];
        x_1[0] = 0;
        int z_2 = 1;
        while (z_2 < 1000) {
          int foo_3 = x_1[z_2 - 1];
          int obj_4 = 0;
          for (int bar_5 = 0; bar_5 < z_2; bar_5++) {
            if (x_1[bar_5] == foo_3) {
              obj_4++;
            }
          }
          x_1[z_2] = obj_4;
          z_2++;
          if (!inArray(foo_3, x_1, z_2 - 1)) {
            x_1[z_2] = 0;
            z_2++;
          }
        }
        for (int bar_5 = 0; bar_5 < 1000; bar_5++) {
          System.out.println(x_1[bar_5]);
        }
      }

      public static boolean inArray(int z_6, int[] z_7, int foo_8) {
        for (int bar_5 = 0; bar_5 < foo_8; bar_5++) {
          if (z_7[bar_5] == z_6) {
            return true;
          }
        }
        return false;
      }
    }