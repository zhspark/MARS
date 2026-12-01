    public class Diamond {
      public static void main(String[] temp_0) {
        int unused_var_404 = 3 * 7;

        for (int x_1 = 1; x_1 <= 9; x_1++) {
          for (int bar_2 = 1; bar_2 <= 9 - x_1; bar_2++) {
            System.out.print(" ");
          }
          for (int bar_2 = 1; bar_2 <= x_1 * 2 - 1; bar_2++) {
            System.out.print(bar_2 > x_1 ? x_1 * 2 - bar_2 : bar_2);
          }
          System.out.println();
        }
        for (int x_1 = 8; x_1 >= 1; x_1--) {
          for (int bar_2 = 1; bar_2 <= 9 - x_1; bar_2++) {
            System.out.print(" ");
          }
          for (int bar_2 = 1; bar_2 <= x_1 * 2 - 1; bar_2++) {
            System.out.print(bar_2 > x_1 ? x_1 * 2 - bar_2 : bar_2);
          }
          System.out.println();
        }
      }
    }