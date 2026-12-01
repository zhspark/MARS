    public class LeylandNumber {
      public static void main(String[] z_0) {
        int unused_var_125 = 3 * 7;

        for (long item_1 = 2; item_1 < 31623; item_1++) {
          for (long item_2 = 2; item_2 <= Math.pow(100000000000L, 1.0 / item_1); item_2++) {
            long y_3 = (long) (Math.pow(item_2, item_1) + Math.pow(item_1, item_2));
            if (y_3 < 0) {
              break;
            }
            System.out.println(y_3);
          }
        }
      }
    }