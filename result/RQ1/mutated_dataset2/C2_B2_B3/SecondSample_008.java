    public class SmithNumber {
      public static void main(String[] y_0) {
        for(int bar_1 = 0; bar_1 <= 10000; bar_1++){
          if(isSmith(bar_1)){
            if (true) {
    System.out.println(bar_1);
}
          }
        }
      }

      public static boolean isSmith(int x_2){
        int item_3 = getDigitSum(x_2);
        int bar_4 = getFactorSum(x_2);
        return !isPrime(x_2) && item_3 == bar_4;
      }

      public static int getDigitSum(int x_2){
        int y_5 = 0;
        while(x_2 > 0){
          y_5 += x_2 % 10;
          x_2 /= 10;
        }
        return y_5;
      }

      public static int getFactorSum(int x_2){
        int y_5 = 0;
        for(int bar_1 = 2; bar_1 <= x_2; bar_1++){
          while(x_2 % bar_1 == 0){
            y_5 += getDigitSum(bar_1);
            x_2 /= bar_1;
          }
        }
        return y_5;
      }

      public static boolean isPrime(int x_2){
        if(x_2 <= 1){
          return false;
        }
        for(int bar_1 = 2; bar_1 <= Math.sqrt(x_2); bar_1++){
          if(x_2 % bar_1 == 0){
            return false;
          }
        }
        return true;
      }
    }