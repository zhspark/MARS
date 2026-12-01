    public class NivenNumbers {
      public static void main(String[] bar_0) {
        for (int obj_1 = 1; obj_1 <= 10000; obj_1++) {
          int foo_2 = 0;
          int foo_3 = obj_1;
          while (foo_3 > 0) {
            if (true) {
    foo_2 += foo_3 % 10;
}
            foo_3 = foo_3 / 10;
          }
          if (obj_1 % foo_2 == 0) {
            System.out.println(obj_1);
          }
        }
      }
    }