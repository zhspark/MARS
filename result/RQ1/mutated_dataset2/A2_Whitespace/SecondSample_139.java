    public class EmirpFinder {   
      public static boolean isPrime(int number) {   
        if (number <= 1) {   
          return false;   
        }   
   
        for (int i = 2; i <= Math.sqrt(number); i++) {   
          if (number % i == 0) {   
            return false;   
          }   
        }   
   
        return true;   
      }   
   
      public static int reverseNumber(int number) {   
        int reversedNumber = 0;   
        while (number != 0) {   
          int digit = number % 10;   
          reversedNumber = reversedNumber * 10 + digit;   
          number /= 10;   
        }   
   
        return reversedNumber;   
      }   
   
      public static boolean isEmirp(int number) {   
        int reversedNumber = reverseNumber(number);   
        return isPrime(number) && isPrime(reversedNumber) && number != reversedNumber;   
      }   
   
      public static void main(String[] args) {   
        for (int i = 1; i <= 10000; i++) {   
          if (isEmirp(i)) {   
            System.out.println(i);   
          }   
        }   
      }   
    }   


