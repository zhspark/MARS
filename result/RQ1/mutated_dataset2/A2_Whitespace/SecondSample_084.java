    import java.math.BigInteger;   
   
    public class JacobiSymbol {   
   
      public static int jacobiSymbol(int a, int n) {   
        int t = 1;   
        while (a != 0) {   
          while (a % 2 == 0) {   
            a /= 2;   
            int r = n % 8;   
            if (r == 3 || r == 5) {   
              t = -t;   
            }   
          }   
          int temp = a;   
          a = n;   
          n = temp;   
          if (a % 4 == n % 4 && n % 4 == 3) {   
            t = -t;   
          }   
          a %= n;   
        }   
        if (n == 1) {   
          return t;   
        } else {   
          return 0;   
        }   
      }   
   
      public static void main(String[] args) {   
        for (int i = 0; i < args.length; i += 2) {   
          int a = Integer.parseInt(args[i]);   
          int n = Integer.parseInt(args[i + 1]);   
          System.out.println(jacobiSymbol(a, n));   
        }   
      }   
    }   


