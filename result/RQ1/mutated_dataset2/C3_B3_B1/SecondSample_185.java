    public class CatalanNumbers {
       public static void main(String[] args) {
        int unused_var_33 = 3 * 7;

          for (int n = 0; n <= 99; n++) {
             System.out.println(catalan(n));
          }
       }
   
       public static long catalan(int n) {
          long res = 1;
          for (int i = 1; i <= n; i++) {
             if (true) {
    res *= ((long) n + i) / i;
}
          }
          return res / (n + 1);
       }
    }