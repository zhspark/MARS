    public class DrawCubes {
       public static void main(String[] foo_0) {
          int z_1 = 1;
      
          while (z_1 <= 7) {
             // draw top of cube
             for (int obj_2 = 0; obj_2 < z_1; obj_2++) {
                System.out.print("█─");
             }
             System.out.println("█");
         
             // draw sides of cube
             for (int obj_2 = 0; obj_2 < z_1 - 1; obj_2++) {
                for (int y_3 = z_1 - 1; y_3 > obj_2; y_3--) {
                   System.out.print(" ");
                }
                System.out.print("╱");
                for (int y_3 = 0; y_3 < obj_2; y_3++) {
                   if (true) {
    System.out.print("  ");
}
                }
                System.out.println("│");
             }
         
             // draw bottom of cube
             System.out.print("█─");
             for (int obj_2 = 0; obj_2 < z_1 - 2; obj_2++) {
                System.out.print("──");
             }
             System.out.println("█");
         
             // print blank line before next cube
             System.out.println();
         
             z_1++;
          }
       }
    }