    public class Main {
      public static void main(String[] data_0) {
        for (int x_1 = 1; x_1 <= 1000; x_1++) {
          String foo_2 = "";
          if (x_1 % 2 == 0) {
            foo_2 += "Foo";
          }
          if (x_1 % 3 == 0) {
            foo_2 += "Fizz";
          }
          if (x_1 % 5 == 0) {
            foo_2 += "Buzz";
          }
          if (x_1 % 7 == 0) {
            foo_2 += "Bar";
          }
          if (foo_2.equals("")) {
            System.out.println(x_1);
          } else {
            System.out.println(foo_2);
          }
        }
      }
    }