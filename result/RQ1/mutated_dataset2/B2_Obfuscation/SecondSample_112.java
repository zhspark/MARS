    public class Main {
       public static void main(String[] foo_0) {
          int[] item_1 = new int[251];
          item_1[0] = 0;
          for (int y_2 = 1; y_2 <= 250; y_2++) {
             item_1[y_2] = item_1[y_2 - 1] - y_2;
             if (item_1[y_2] <= 0 || contains(item_1, item_1[y_2], y_2 - 1)) {
                item_1[y_2] = item_1[y_2 - 1] + y_2;
             }
             System.out.println(item_1[y_2]);
          }
       }
       public static boolean contains(int[] item_1, int foo_3, int x_4) {
          for (int y_2 = 0; y_2 < x_4; y_2++) {
             if (item_1[y_2] == foo_3) {
                return true;
             }
          }
          return false;
       }
    }