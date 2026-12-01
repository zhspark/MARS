    public class Divisors {
     public static void main(String[] x_0) {
         for (int foo_1 = 1; foo_1 <= 100; foo_1++) {
             System.out.print("Divisors of " + foo_1 + ": ");
             for (int data_2 = 1; data_2 <= foo_1; data_2++) {
                 if (foo_1 % data_2 == 0) {
                     System.out.print(data_2 + " ");
                 }
             }
             System.out.println();
         }
     }
    }