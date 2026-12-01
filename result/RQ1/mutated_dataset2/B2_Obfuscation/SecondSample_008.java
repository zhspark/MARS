    public class SmithNumber {
      public static void main(String[] bar_0) {
        for(int val_1 = 0; val_1 <= 10000; val_1++){
          if(isSmith(val_1)){
            System.out.println(val_1);
          }
        }
      }

      public static boolean isSmith(int y_2){
        int item_3 = getDigitSum(y_2);
        int data_4 = getFactorSum(y_2);
        return !isPrime(y_2) && item_3 == data_4;
      }

      public static int getDigitSum(int y_2){
        int val_5 = 0;
        while(y_2 > 0){
          val_5 += y_2 % 10;
          y_2 /= 10;
        }
        return val_5;
      }

      public static int getFactorSum(int y_2){
        int val_5 = 0;
        for(int val_1 = 2; val_1 <= y_2; val_1++){
          while(y_2 % val_1 == 0){
            val_5 += getDigitSum(val_1);
            y_2 /= val_1;
          }
        }
        return val_5;
      }

      public static boolean isPrime(int y_2){
        if(y_2 <= 1){
          return false;
        }
        for(int val_1 = 2; val_1 <= Math.sqrt(y_2); val_1++){
          if(y_2 % val_1 == 0){
            return false;
          }
        }
        return true;
      }
    }