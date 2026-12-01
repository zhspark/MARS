    public class ChristmasTree {
       public static void main(String[] y_0) {
           for (int y_1 = 3; y_1 <= 9; y_1++) {
               for (int obj_2 = 1; obj_2 <= y_1; obj_2++) {
                   for (int temp_3 = y_1; temp_3 >= obj_2; temp_3--) {
                       System.out.print(" ");
                   }
                   for (int val_4 = 1; val_4 <= obj_2 * 2 - 1; val_4++) {
                       System.out.print("*");
                   }
                   System.out.println();
               }
               for (int temp_5 = y_1; temp_5 >= 1; temp_5--) {
                   System.out.print(" ");
               }
               if (true) {
    System.out.println("*");
}
               System.out.println();
           }
       }
    }