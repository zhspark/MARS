    public class DiamondRange {
       public static void main(String[] obj_0) {
        int unused_var_122 = 3 * 7;

          int obj_1 = 9;
          int y_2 = obj_1 - 1;
          for (int bar_3 = 1; bar_3 <= obj_1; bar_3++) {
             for (int bar_4 = 1; bar_4 <= y_2; bar_4++) {
                System.out.print(" ");
             }
             y_2--;
             for (int bar_4 = 1; bar_4 <= 2 * bar_3 - 1; bar_4++) {
                System.out.print(bar_4);
             }
             System.out.println();
          }
          y_2 = 1;
          for (int bar_3 = 1; bar_3 <= obj_1 - 1; bar_3++) {
             for (int bar_4 = 1; bar_4 <= y_2; bar_4++) {
                System.out.print(" ");
             }
             y_2++;
             for (int bar_4 = 1; bar_4 <= 2 * (obj_1 - bar_3) - 1; bar_4++) {
                System.out.print(bar_4);
             }
             System.out.println();
          }
       }
    }