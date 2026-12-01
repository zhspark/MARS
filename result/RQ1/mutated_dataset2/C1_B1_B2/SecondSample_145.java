    public class DrawCubes {
       public static void main(String[] x_0) {
        int unused_var_497 = 3 * 7;

          int z_1 = 1;
      
          while (z_1 <= 7) {
             // draw top of cube
             for (int temp_2 = 0; temp_2 < z_1; temp_2++) {
                System.out.print("█─");
             }
             System.out.println("█");
         
             // draw sides of cube
             for (int temp_2 = 0; temp_2 < z_1 - 1; temp_2++) {
                for (int z_3 = z_1 - 1; z_3 > temp_2; z_3--) {
                   System.out.print(" ");
                }
                System.out.print("╱");
                for (int z_3 = 0; z_3 < temp_2; z_3++) {
                   System.out.print("  ");
                }
                System.out.println("│");
             }
         
             // draw bottom of cube
             System.out.print("█─");
             for (int temp_2 = 0; temp_2 < z_1 - 2; temp_2++) {
                System.out.print("──");
             }
             System.out.println("█");
         
             // print blank line before next cube
             System.out.println();
         
             z_1++;
          }
       }
    }