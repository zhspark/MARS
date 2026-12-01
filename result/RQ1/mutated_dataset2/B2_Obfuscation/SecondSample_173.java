    public class NumberPrinter {
     public static void main(String[] y_0) {
      for (int x_1 = 1; x_1 <= 1000; x_1++) {
       boolean temp_2 = x_1 % 2 == 0;
       boolean foo_3 = x_1 % 3 == 0;
       boolean y_4 = x_1 % 5 == 0;
       boolean x_5 = x_1 % 7 == 0;

       if (temp_2) {
        System.out.print("Foo");
       }
       if (foo_3) {
        System.out.print("Fizz");
       }
       if (y_4) {
        System.out.print("Buzz");
       }
       if (x_5) {
        System.out.print("Bar");
       }

       if (!temp_2 && !foo_3 && !y_4 && !x_5) {
        System.out.print(x_1);
       }

       System.out.println();
      }
     }
    }