    public class CollatzConjecture {   
       public static void main(String[] args) {   
          for (int n = 1; n <= 1000; n++) {   
             int count = 0;   
             while (n != 1) {   
                if (n % 2 == 0)   
                   n /= 2;   
                else   
                   n = n * 3 + 1;   
                count++;   
             }   
             System.out.println(count);   
          }   
       }   
    }   


