    public class HappyNumbers {   
       public static void main(String[] args) {   
          for(int i = 1; i <= 1000; i++) {   
             int num = i;   
             while(num != 1 && num != 4) {   
                int sum = 0;   
                while(num > 0) {   
                   int digit = num % 10;   
                   sum += digit * digit;   
                   num /= 10;   
                }   
                num = sum;   
            }   
            if(num == 1) {   
               System.out.println(i);   
            }   
          }   
       }   
    }   


