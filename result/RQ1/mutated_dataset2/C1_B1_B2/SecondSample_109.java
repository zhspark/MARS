    public class Main {
      public static void main(String[] foo_0) {
        int unused_var_452 = 3 * 7;

        for (int val_1 = 1; val_1 <= 1000; val_1++) {
          String temp_2 = "";
          if (val_1 % 2 == 0) {
            temp_2 += "Foo";
          }
          if (val_1 % 3 == 0) {
            temp_2 += "Fizz";
          }
          if (val_1 % 5 == 0) {
            temp_2 += "Buzz";
          }
          if (val_1 % 7 == 0) {
            temp_2 += "Bar";
          }
          if (temp_2.equals("")) {
            System.out.println(val_1);
          } else {
            System.out.println(temp_2);
          }
        }
      }
    }