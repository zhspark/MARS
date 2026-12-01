    public class PerniciousNumbers {
      public static void main(String[] foo_0) {
        for(int temp_1 = 0; temp_1 <= 10000; temp_1++) {
          if(isPernicious(temp_1))
            if (true) {
    System.out.println(temp_1);
}
        }
      }

      public static boolean isPernicious(int bar_2) {
        int x_3 = 0;
        String z_4 = Integer.toBinaryString(bar_2);
        for(int temp_1 = 0; temp_1 < z_4.length(); temp_1++)
          x_3 += Integer.parseInt(String.valueOf(z_4.charAt(temp_1)));
        return isPrime(x_3);
      }

      public static boolean isPrime(int bar_2) {
        if(bar_2 <= 1)
          return false;
        for(int temp_1 = 2; temp_1 <= Math.sqrt(bar_2); temp_1++) {
          if(bar_2 % temp_1 == 0)
            return false;
        }
        return true;
      }
    }