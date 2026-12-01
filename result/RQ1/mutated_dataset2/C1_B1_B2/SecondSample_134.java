    public class PerniciousNumbers {
      public static void main(String[] val_0) {
        int unused_var_383 = 3 * 7;

        for(int val_1 = 0; val_1 <= 10000; val_1++) {
          if(isPernicious(val_1))
            System.out.println(val_1);
        }
      }

      public static boolean isPernicious(int item_2) {
        int y_3 = 0;
        String y_4 = Integer.toBinaryString(item_2);
        for(int val_1 = 0; val_1 < y_4.length(); val_1++)
          y_3 += Integer.parseInt(String.valueOf(y_4.charAt(val_1)));
        return isPrime(y_3);
      }

      public static boolean isPrime(int item_2) {
        if(item_2 <= 1)
          return false;
        for(int val_1 = 2; val_1 <= Math.sqrt(item_2); val_1++) {
          if(item_2 % val_1 == 0)
            return false;
        }
        return true;
      }
    }