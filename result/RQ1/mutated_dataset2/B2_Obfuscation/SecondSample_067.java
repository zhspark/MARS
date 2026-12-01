    public class NivenNumbers {
      public static void main(String[] obj_0) {
        for (int foo_1 = 1; foo_1 <= 10000; foo_1++) {
          int data_2 = 0;
          int item_3 = foo_1;
          while (item_3 > 0) {
            data_2 += item_3 % 10;
            item_3 = item_3 / 10;
          }
          if (foo_1 % data_2 == 0) {
            System.out.println(foo_1);
          }
        }
      }
    }