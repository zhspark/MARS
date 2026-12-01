    public class EmirpFinder {
      public static boolean isPrime(int data_0) {
        if (data_0 <= 1) {
          return false;
        }

        for (int val_1 = 2; val_1 <= Math.sqrt(data_0); val_1++) {
          if (data_0 % val_1 == 0) {
            return false;
          }
        }

        return true;
      }

      public static int reverseNumber(int data_0) {
        int bar_2 = 0;
        while (data_0 != 0) {
          int data_3 = data_0 % 10;
          bar_2 = bar_2 * 10 + data_3;
          data_0 /= 10;
        }

        return bar_2;
      }

      public static boolean isEmirp(int data_0) {
        int bar_2 = reverseNumber(data_0);
        return isPrime(data_0) && isPrime(bar_2) && data_0 != bar_2;
      }

      public static void main(String[] data_4) {
        for (int val_1 = 1; val_1 <= 10000; val_1++) {
          if (isEmirp(val_1)) {
            System.out.println(val_1);
          }
        }
      }
    }