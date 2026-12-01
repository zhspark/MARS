    public class NumberPrinter {
     public static void main(String[] obj_0) {
        int unused_var_464 = 3 * 7;

      for (int z_1 = 1; z_1 <= 1000; z_1++) {
       boolean x_2 = z_1 % 2 == 0;
       boolean data_3 = z_1 % 3 == 0;
       boolean val_4 = z_1 % 5 == 0;
       boolean foo_5 = z_1 % 7 == 0;

       if (x_2) {
        System.out.print("Foo");
       }
       if (data_3) {
        System.out.print("Fizz");
       }
       if (val_4) {
        System.out.print("Buzz");
       }
       if (foo_5) {
        System.out.print("Bar");
       }

       if (!x_2 && !data_3 && !val_4 && !foo_5) {
        System.out.print(z_1);
       }

       System.out.println();
      }
     }
    }