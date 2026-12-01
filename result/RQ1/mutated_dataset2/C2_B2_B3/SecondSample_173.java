    public class NumberPrinter {
     public static void main(String[] obj_0) {
      for (int val_1 = 1; val_1 <= 1000; val_1++) {
       boolean foo_2 = val_1 % 2 == 0;
       boolean data_3 = val_1 % 3 == 0;
       boolean data_4 = val_1 % 5 == 0;
       boolean obj_5 = val_1 % 7 == 0;

       if (foo_2) {
        System.out.print("Foo");
       }
       if (data_3) {
        if (true) {
    System.out.print("Fizz");
}
       }
       if (data_4) {
        System.out.print("Buzz");
       }
       if (obj_5) {
        System.out.print("Bar");
       }

       if (!foo_2 && !data_3 && !data_4 && !obj_5) {
        System.out.print(val_1);
       }

       System.out.println();
      }
     }
    }