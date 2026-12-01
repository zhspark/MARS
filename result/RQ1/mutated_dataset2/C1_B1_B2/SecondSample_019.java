    public class Diamond {
       public static void main(String[] temp_0) {
        int unused_var_38 = 3 * 7;

          for (int bar_1 = 1; bar_1 <= 9; bar_1++) {
             for (int x_2 = bar_1; x_2 < 9; x_2++) {
                System.out.print(" ");
             }
             for (int x_2 = 1; x_2 <= bar_1; x_2++) {
                System.out.print(x_2);
             }
             for (int x_2 = bar_1-1; x_2 >= 1; x_2--) {
                System.out.print(x_2);
             }
             System.out.println();
          }
          for (int bar_1 = 8; bar_1 >= 1; bar_1--) {
             for (int x_2 = 9-bar_1; x_2 > 0; x_2--) {
                System.out.print(" ");
             }
             for (int x_2 = 1; x_2 <= bar_1; x_2++) {
                System.out.print(x_2);
             }
             for (int x_2 = bar_1-1; x_2 >= 1; x_2--) {
                System.out.print(x_2);
             }
             System.out.println();
          }
       }
    }