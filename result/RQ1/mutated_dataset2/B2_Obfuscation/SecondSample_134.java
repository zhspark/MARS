    public class PerniciousNumbers {
      public static void main(String[] bar_0) {
        for(int y_1 = 0; y_1 <= 10000; y_1++) {
          if(isPernicious(y_1))
            System.out.println(y_1);
        }
      }

      public static boolean isPernicious(int bar_2) {
        int item_3 = 0;
        String z_4 = Integer.toBinaryString(bar_2);
        for(int y_1 = 0; y_1 < z_4.length(); y_1++)
          item_3 += Integer.parseInt(String.valueOf(z_4.charAt(y_1)));
        return isPrime(item_3);
      }

      public static boolean isPrime(int bar_2) {
        if(bar_2 <= 1)
          return false;
        for(int y_1 = 2; y_1 <= Math.sqrt(bar_2); y_1++) {
          if(bar_2 % y_1 == 0)
            return false;
        }
        return true;
      }
    }