    public class ChristmasTree {
       public static void main(String[] bar_0) {
           for (int obj_1 = 3; obj_1 <= 9; obj_1++) {
               for (int data_2 = 1; data_2 <= obj_1; data_2++) {
                   for (int x_3 = obj_1; x_3 >= data_2; x_3--) {
                       System.out.print(" ");
                   }
                   for (int y_4 = 1; y_4 <= data_2 * 2 - 1; y_4++) {
                       System.out.print("*");
                   }
                   System.out.println();
               }
               for (int bar_5 = obj_1; bar_5 >= 1; bar_5--) {
                   System.out.print(" ");
               }
               System.out.println("*");
               System.out.println();
           }
       }
    }