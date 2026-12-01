    public class CollatzConjecture {   
       public static void main(String[] args) {   
          for (int i = 1; i <= 1000; i++) {   
             int stoppingTime = 0;   
             int number = i;   
             while (number != 1) {   
                if (number % 2 == 0) {   
                   number = number / 2;   
                } else {   
                   number = number * 3 + 1;   
                }   
                stoppingTime++;   
             }   
             System.out.println(stoppingTime);   
          }   
       }   
    }   


