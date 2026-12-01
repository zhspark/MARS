    class Main {
      public static void main(String[] x_0) {
        for (int obj_1 = 1; obj_1 <= 1000; obj_1++) {
          String foo_2 = "";
          if (obj_1 % 2 == 0) {
            foo_2 += "Foo";
          }
          if (obj_1 % 3 == 0) {
            foo_2 += "Fizz";
          }
          if (obj_1 % 5 == 0) {
            foo_2 += "Buzz";
          }
          if (obj_1 % 7 == 0) {
            foo_2 += "Bar";
          }
          if (foo_2.equals("")) {
            System.out.println(obj_1);
          } else {
            System.out.println(foo_2);
          }
        }
      }
    }