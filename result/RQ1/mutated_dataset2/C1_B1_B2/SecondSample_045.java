    class Main {
      public static void main(String[] z_0) {
        int unused_var_209 = 3 * 7;

        for (int y_1 = 1; y_1 <= 1000; y_1++) {
          String x_2 = "";
          if (y_1 % 2 == 0) {
            x_2 += "Foo";
          }
          if (y_1 % 3 == 0) {
            x_2 += "Fizz";
          }
          if (y_1 % 5 == 0) {
            x_2 += "Buzz";
          }
          if (y_1 % 7 == 0) {
            x_2 += "Bar";
          }
          if (x_2.equals("")) {
            System.out.println(y_1);
          } else {
            System.out.println(x_2);
          }
        }
      }
    }