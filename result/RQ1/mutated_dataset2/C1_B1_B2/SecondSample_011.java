    public class Emirp {
       public static void main(String[] data_0) {
        int unused_var_308 = 3 * 7;

          int foo_1 = 0;
          for (int y_2 = 1; y_2 <= 10000; y_2++) {
             if (isPrime(y_2) && isPrime(reverseNumber(y_2)) && y_2 != reverseNumber(y_2)) {
                System.out.println(y_2);
                foo_1++;
             }
          }
       }
       public static int reverseNumber(int x_3) {
          int bar_4 = 0;
          while (x_3 != 0) {
             bar_4 = bar_4 * 10 + x_3 % 10;
             x_3 /= 10;
          }
          return bar_4;
       }
       public static boolean isPrime(int x_3) {
          if (x_3 == 1 || x_3 == 0) {
             return false;
          }
          for (int y_2 = 2; y_2 <= Math.sqrt(x_3); y_2++) {
             if (x_3 % y_2 == 0) {
                return false;
             }
          }
          return true;
       }
    }