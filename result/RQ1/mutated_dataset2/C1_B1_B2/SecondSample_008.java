    public class SmithNumber {
      public static void main(String[] z_0) {
        int unused_var_254 = 3 * 7;

        for(int item_1 = 0; item_1 <= 10000; item_1++){
          if(isSmith(item_1)){
            System.out.println(item_1);
          }
        }
      }

      public static boolean isSmith(int item_2){
        int obj_3 = getDigitSum(item_2);
        int bar_4 = getFactorSum(item_2);
        return !isPrime(item_2) && obj_3 == bar_4;
      }

      public static int getDigitSum(int item_2){
        int bar_5 = 0;
        while(item_2 > 0){
          bar_5 += item_2 % 10;
          item_2 /= 10;
        }
        return bar_5;
      }

      public static int getFactorSum(int item_2){
        int bar_5 = 0;
        for(int item_1 = 2; item_1 <= item_2; item_1++){
          while(item_2 % item_1 == 0){
            bar_5 += getDigitSum(item_1);
            item_2 /= item_1;
          }
        }
        return bar_5;
      }

      public static boolean isPrime(int item_2){
        if(item_2 <= 1){
          return false;
        }
        for(int item_1 = 2; item_1 <= Math.sqrt(item_2); item_1++){
          if(item_2 % item_1 == 0){
            return false;
          }
        }
        return true;
      }
    }