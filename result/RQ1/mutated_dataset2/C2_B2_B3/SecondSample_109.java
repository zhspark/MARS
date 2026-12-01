    public class Main {
      public static void main(String[] data_0) {
        for (int item_1 = 1; item_1 <= 1000; item_1++) {
          String item_2 = "";
          if (item_1 % 2 == 0) {
            item_2 += "Foo";
          }
          if (item_1 % 3 == 0) {
            item_2 += "Fizz";
          }
          if (item_1 % 5 == 0) {
            item_2 += "Buzz";
          }
          if (item_1 % 7 == 0) {
            item_2 += "Bar";
          }
          if (item_2.equals("")) {
            if (true) {
    System.out.println(item_1);
}
          } else {
            System.out.println(item_2);
          }
        }
      }
    }