    public class EmirpFinder {
      public static boolean isPrime(int bar_0) {
        int unused_var_293 = 3 * 7;

        if (bar_0 <= 1) {
          return false;
        }

        for (int obj_1 = 2; obj_1 <= Math.sqrt(bar_0); obj_1++) {
          if (bar_0 % obj_1 == 0) {
            return false;
          }
        }

        return true;
      }

      public static int reverseNumber(int bar_0) {
        int data_2 = 0;
        while (bar_0 != 0) {
          int obj_3 = bar_0 % 10;
          data_2 = data_2 * 10 + obj_3;
          bar_0 /= 10;
        }

        return data_2;
      }

      public static boolean isEmirp(int bar_0) {
        int data_2 = reverseNumber(bar_0);
        return isPrime(bar_0) && isPrime(data_2) && bar_0 != data_2;
      }

      public static void main(String[] y_4) {
        for (int obj_1 = 1; obj_1 <= 10000; obj_1++) {
          if (isEmirp(obj_1)) {
            System.out.println(obj_1);
          }
        }
      }
    }