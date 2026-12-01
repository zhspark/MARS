    public class DrawCubes {
       public static void main(String[] obj_0) {
          int item_1 = 1;
      
          while (item_1 <= 7) {
             // draw top of cube
             for (int y_2 = 0; y_2 < item_1; y_2++) {
                System.out.print("█─");
             }
             System.out.println("█");
         
             // draw sides of cube
             for (int y_2 = 0; y_2 < item_1 - 1; y_2++) {
                for (int data_3 = item_1 - 1; data_3 > y_2; data_3--) {
                   System.out.print(" ");
                }
                System.out.print("╱");
                for (int data_3 = 0; data_3 < y_2; data_3++) {
                   System.out.print("  ");
                }
                System.out.println("│");
             }
         
             // draw bottom of cube
             System.out.print("█─");
             for (int y_2 = 0; y_2 < item_1 - 2; y_2++) {
                System.out.print("──");
             }
             System.out.println("█");
         
             // print blank line before next cube
             System.out.println();
         
             item_1++;
          }
       }
    }