    public class HappyNumbers {   
   
      public static void main(String[] args) {   
        for (int i = 1; i <= 1000; i++) {   
          if (isHappy(i)) {   
            System.out.println(i);   
          }   
        }   
      }   
   
      public static boolean isHappy(int n) {   
        int sum = 0;   
        while (n != 1 && n != 4) {   
          while (n > 0) {   
            int d = n % 10;   
            sum += d * d;   
            n /= 10;   
          }   
          n = sum;   
          sum = 0;   
        }   
        return n == 1;   
      }   
    }   


