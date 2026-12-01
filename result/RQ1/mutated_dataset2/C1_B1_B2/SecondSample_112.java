    public class Main {
       public static void main(String[] data_0) {
        int unused_var_491 = 3 * 7;

          int[] item_1 = new int[251];
          item_1[0] = 0;
          for (int item_2 = 1; item_2 <= 250; item_2++) {
             item_1[item_2] = item_1[item_2 - 1] - item_2;
             if (item_1[item_2] <= 0 || contains(item_1, item_1[item_2], item_2 - 1)) {
                item_1[item_2] = item_1[item_2 - 1] + item_2;
             }
             System.out.println(item_1[item_2]);
          }
       }
       public static boolean contains(int[] item_1, int item_3, int z_4) {
          for (int item_2 = 0; item_2 < z_4; item_2++) {
             if (item_1[item_2] == item_3) {
                return true;
             }
          }
          return false;
       }
    }