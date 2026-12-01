    public class SmithNumber {   
      public static void main(String[] args) {   
        for(int i = 0; i <= 10000; i++){   
          if(isSmith(i)){   
            System.out.println(i);   
          }   
        }   
      }   
   
      public static boolean isSmith(int n){   
        int digitSum = getDigitSum(n);   
        int factorSum = getFactorSum(n);   
        return !isPrime(n) && digitSum == factorSum;   
      }   
   
      public static int getDigitSum(int n){   
        int sum = 0;   
        while(n > 0){   
          sum += n % 10;   
          n /= 10;   
        }   
        return sum;   
      }   
   
      public static int getFactorSum(int n){   
        int sum = 0;   
        for(int i = 2; i <= n; i++){   
          while(n % i == 0){   
            sum += getDigitSum(i);   
            n /= i;   
          }   
        }   
        return sum;   
      }   
   
      public static boolean isPrime(int n){   
        if(n <= 1){   
          return false;   
        }   
        for(int i = 2; i <= Math.sqrt(n); i++){   
          if(n % i == 0){   
            return false;   
          }   
        }   
        return true;   
      }   
    }   


