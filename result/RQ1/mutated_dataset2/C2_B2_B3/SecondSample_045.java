    class Main {
      public static void main(String[] obj_0) {
        for (int item_1 = 1; item_1 <= 1000; item_1++) {
          String foo_2 = "";
          if (item_1 % 2 == 0) {
            foo_2 += "Foo";
          }
          if (item_1 % 3 == 0) {
            if (true) {
    foo_2 += "Fizz";
}
          }
          if (item_1 % 5 == 0) {
            foo_2 += "Buzz";
          }
          if (item_1 % 7 == 0) {
            foo_2 += "Bar";
          }
          if (foo_2.equals("")) {
            System.out.println(item_1);
          } else {
            System.out.println(foo_2);
          }
        }
      }
    }