    import java.util.Scanner;   
   
    public class JacobiSymbol {   
       public static void main(String[] args) {   
          Scanner sc = new Scanner(System.in);   
          int a = Integer.parseInt(args[0]);   
          int n = Integer.parseInt(args[1]);   
          int res = jacobi(a, n);   
          System.out.println("J(" + a + ", " + n + ") = " + res);   
          sc.close();   
       }   
   
       public static int jacobi(int a, int n) {   
          int res = 1;   
   
          while (a > 1) {   
             a %= n;   
             if (a == 0) {   
                return 0;   
             }   
             int e = 0;   
             while (a % 2 == 0) {   
                a /= 2;   
                e++;   
             }   
   
             if (e % 2 == 1 && (n % 8 == 3 || n % 8 == 5)) {   
                res = -res;   
             }   
   
             if (a == 1) {   
                return res;   
             }   
   
             if (a % 4 == 3 && n % 4 == 3) {   
                res = -res;   
             }   
   
             int temp = a;   
             a = n;   
             n = temp;   
             res *= -1;   
          }   
   
          return res;   
       }   
    }   


