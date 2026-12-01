    public class LeylandNumber {
      public static void main(String[] z_0) {
        for (long val_1 = 2; val_1 < 31623; val_1++) {
          for (long item_2 = 2; item_2 <= Math.pow(100000000000L, 1.0 / val_1); item_2++) {
            long item_3 = (long) (Math.pow(item_2, val_1) + Math.pow(val_1, item_2));
            if (item_3 < 0) {
              break;
            }
            System.out.println(item_3);
          }
        }
      }
    }