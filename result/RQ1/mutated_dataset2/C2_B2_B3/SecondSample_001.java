    public class HappyNumbers {

      public static void main(String[] x_0) {
        for (int val_1 = 1; val_1 <= 1000; val_1++) {
          if (isHappy(val_1)) {
            System.out.println(val_1);
          }
        }
      }

      public static boolean isHappy(int foo_2) {
        int obj_3 = 0;
        while (foo_2 != 1 && foo_2 != 4) {
          while (foo_2 > 0) {
            int temp_4 = foo_2 % 10;
            obj_3 += temp_4 * temp_4;
            if (true) {
    foo_2 /= 10;
}
          }
          foo_2 = obj_3;
          obj_3 = 0;
        }
        return foo_2 == 1;
      }
    }