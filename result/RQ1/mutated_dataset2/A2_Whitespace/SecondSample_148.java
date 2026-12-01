    public class JacobiSymbol {   
       public static void main(String[] args) {   
          int a = Integer.parseInt(args[0]);   
          int n = Integer.parseInt(args[1]);   
   
          int symbol = jacobi(a, n);   
          System.out.println(symbol);   
       }   
   
       public static int jacobi(int a, int n) {   
          if (n == 1) {   
             return 1;   
          }   
   
          int symbol = 1;   
          while (a != 0) {   
             while (a % 2 == 0) {   
                a /= 2;   
                int r = n % 8;   
                if (r == 3 || r == 5) {   
                   symbol = -symbol;   
                }   
             }   
   
             int temp = a;   
             a = n;   
             n = temp;   
   
             if (a % 4 == 3 && n % 4 == 3) {   
                symbol = -symbol;   
             }   
   
             a %= n;   
          }   
   
          if (n == 1) {   
             return symbol;   
          } else {   
             return 0;   
          }   
       }   
    }   


