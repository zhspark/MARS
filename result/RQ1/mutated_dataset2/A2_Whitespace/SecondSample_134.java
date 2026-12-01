    public class PerniciousNumbers {   
      public static void main(String[] args) {   
        for(int i = 0; i <= 10000; i++) {   
          if(isPernicious(i))   
            System.out.println(i);   
        }   
      }   
   
      public static boolean isPernicious(int num) {   
        int sum = 0;   
        String binary = Integer.toBinaryString(num);   
        for(int i = 0; i < binary.length(); i++)   
          sum += Integer.parseInt(String.valueOf(binary.charAt(i)));   
        return isPrime(sum);   
      }   
   
      public static boolean isPrime(int num) {   
        if(num <= 1)   
          return false;   
        for(int i = 2; i <= Math.sqrt(num); i++) {   
          if(num % i == 0)   
            return false;   
        }   
        return true;   
      }   
    }   


