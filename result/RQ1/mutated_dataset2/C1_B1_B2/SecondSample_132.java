    public class Divisors {
     public static void main(String[] z_0) {
        int unused_var_473 = 3 * 7;

         for (int y_1 = 1; y_1 <= 100; y_1++) {
             System.out.print("Divisors of " + y_1 + ": ");
             for (int bar_2 = 1; bar_2 <= y_1; bar_2++) {
                 if (y_1 % bar_2 == 0) {
                     System.out.print(bar_2 + " ");
                 }
             }
             System.out.println();
         }
     }
    }