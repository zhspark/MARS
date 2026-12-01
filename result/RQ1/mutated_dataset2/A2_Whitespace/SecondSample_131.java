    public class NivenNumbers {   
       public static void main(String[] args) {   
          for(int i=1; i<=10000; i++){   
             int sum = 0;   
             int num = i;   
             while(num != 0){   
                int digit = num % 10;   
                sum += digit;   
                num /= 10;   
             }   
             if(i % sum == 0){   
                System.out.println(i);   
             }   
          }   
       }   
    }   


