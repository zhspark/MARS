    public class DiamondRange {
       public static void main(String[] data_0) {
          int val_1 = 9;
          int foo_2 = val_1 - 1;
          for (int x_3 = 1; x_3 <= val_1; x_3++) {
             for (int val_4 = 1; val_4 <= foo_2; val_4++) {
                System.out.print(" ");
             }
             foo_2--;
             for (int val_4 = 1; val_4 <= 2 * x_3 - 1; val_4++) {
                System.out.print(val_4);
             }
             System.out.println();
          }
          foo_2 = 1;
          for (int x_3 = 1; x_3 <= val_1 - 1; x_3++) {
             for (int val_4 = 1; val_4 <= foo_2; val_4++) {
                System.out.print(" ");
             }
             foo_2++;
             for (int val_4 = 1; val_4 <= 2 * (val_1 - x_3) - 1; val_4++) {
                System.out.print(val_4);
             }
             System.out.println();
          }
       }
    }