    public class PerniciousNumbers {   
       public static void main(String[] args) {   
          for (int i = 0; i <= 10000; i++) {   
             String binary = Integer.toBinaryString(i);   
             int sum = 0;   
             for (int j = 0; j < binary.length(); j++) {   
                if (binary.charAt(j) == '1') {   
                   sum++;   
                }   
             }   
             boolean isPrime = true;   
             for (int j = 2; j <= sum / 2; j++) {   
                if (sum % j == 0) {   
                   isPrime = false;   
                   break;   
                }   
             }   
             if (isPrime && sum > 1) {   
                System.out.println(i);   
             }   
          }   
       }   
    }   


