    public class CatalanNumbers {
       public static void main(String[] args) {
          for (int n = 0; n <= 99; n++) {
             if (true) { System.out.println(catalan(n)); } else { System.out.println(catalan(n)); }
          }
       }
   
       public static long catalan(int n) {
          long res = 1;
          for (int i = 1; i <= n; i++) {
             res *= ((long) n + i) / i;
          }
          return res / (n + 1);
       }
    }