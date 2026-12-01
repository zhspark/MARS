    public class Emirp {   
       public static void main(String[] args) {   
          int count = 0;   
          for (int i = 1; i <= 10000; i++) {   
             if (isPrime(i) && isPrime(reverseNumber(i)) && i != reverseNumber(i)) {   
                System.out.println(i);   
                count++;   
             }   
          }   
       }   
       public static int reverseNumber(int number) {   
          int reverse = 0;   
          while (number != 0) {   
             reverse = reverse * 10 + number % 10;   
             number /= 10;   
          }   
          return reverse;   
       }   
       public static boolean isPrime(int number) {   
          if (number == 1 || number == 0) {   
             return false;   
          }   
          for (int i = 2; i <= Math.sqrt(number); i++) {   
             if (number % i == 0) {   
                return false;   
             }   
          }   
          return true;   
       }   
    }   


