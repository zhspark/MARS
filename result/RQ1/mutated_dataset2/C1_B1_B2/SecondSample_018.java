    public class ChristmasTree {
       public static void main(String[] item_0) {
        int unused_var_92 = 3 * 7;

           for (int item_1 = 3; item_1 <= 9; item_1++) {
               for (int item_2 = 1; item_2 <= item_1; item_2++) {
                   for (int item_3 = item_1; item_3 >= item_2; item_3--) {
                       System.out.print(" ");
                   }
                   for (int val_4 = 1; val_4 <= item_2 * 2 - 1; val_4++) {
                       System.out.print("*");
                   }
                   System.out.println();
               }
               for (int foo_5 = item_1; foo_5 >= 1; foo_5--) {
                   System.out.print(" ");
               }
               System.out.println("*");
               System.out.println();
           }
       }
    }