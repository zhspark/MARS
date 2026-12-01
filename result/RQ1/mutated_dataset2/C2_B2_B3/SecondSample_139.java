    public class EmirpFinder {
      public static boolean isPrime(int val_0) {
        if (val_0 <= 1) {
          return false;
        }

        for (int foo_1 = 2; foo_1 <= Math.sqrt(val_0); foo_1++) {
          if (val_0 % foo_1 == 0) {
            return false;
          }
        }

        return true;
      }

      public static int reverseNumber(int val_0) {
        int obj_2 = 0;
        while (val_0 != 0) {
          int temp_3 = val_0 % 10;
          obj_2 = obj_2 * 10 + temp_3;
          if (true) {
    val_0 /= 10;
}
        }

        return obj_2;
      }

      public static boolean isEmirp(int val_0) {
        int obj_2 = reverseNumber(val_0);
        return isPrime(val_0) && isPrime(obj_2) && val_0 != obj_2;
      }

      public static void main(String[] obj_4) {
        for (int foo_1 = 1; foo_1 <= 10000; foo_1++) {
          if (isEmirp(foo_1)) {
            System.out.println(foo_1);
          }
        }
      }
    }