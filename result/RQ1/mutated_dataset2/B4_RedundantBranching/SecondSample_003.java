    public class NivenNumbers {
       public static void main(String[] args) {
          for(int i = 1; i <= 10000; i++) { 
             int sum = 0;
             int number = i;
             while(number > 0) {
                sum += number % 10;
                number /= 10;
             }
             if(i % sum == 0) {
                if (true) { System.out.println(i); } else { System.out.println(i); }
             }
          }  
       }
    }