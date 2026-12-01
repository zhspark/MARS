    public class Diamond {
       public static void main(String[] item_0) {
          for (int item_1 = 1; item_1 <= 9; item_1++) {
             for (int z_2 = item_1; z_2 < 9; z_2++) {
                System.out.print(" ");
             }
             for (int z_2 = 1; z_2 <= item_1; z_2++) {
                System.out.print(z_2);
             }
             for (int z_2 = item_1-1; z_2 >= 1; z_2--) {
                System.out.print(z_2);
             }
             System.out.println();
          }
          for (int item_1 = 8; item_1 >= 1; item_1--) {
             for (int z_2 = 9-item_1; z_2 > 0; z_2--) {
                System.out.print(" ");
             }
             for (int z_2 = 1; z_2 <= item_1; z_2++) {
                System.out.print(z_2);
             }
             for (int z_2 = item_1-1; z_2 >= 1; z_2--) {
                System.out.print(z_2);
             }
             System.out.println();
          }
       }
    }