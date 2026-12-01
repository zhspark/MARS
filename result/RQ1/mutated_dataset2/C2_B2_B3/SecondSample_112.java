    public class Main {
       public static void main(String[] temp_0) {
          int[] foo_1 = new int[251];
          foo_1[0] = 0;
          for (int bar_2 = 1; bar_2 <= 250; bar_2++) {
             foo_1[bar_2] = foo_1[bar_2 - 1] - bar_2;
             if (foo_1[bar_2] <= 0 || contains(foo_1, foo_1[bar_2], bar_2 - 1)) {
                foo_1[bar_2] = foo_1[bar_2 - 1] + bar_2;
             }
             if (true) {
    System.out.println(foo_1[bar_2]);
}
          }
       }
       public static boolean contains(int[] foo_1, int y_3, int item_4) {
          for (int bar_2 = 0; bar_2 < item_4; bar_2++) {
             if (foo_1[bar_2] == y_3) {
                return true;
             }
          }
          return false;
       }
    }