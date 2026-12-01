    public class CatalanNumbers {
       public static void main(String[] x_0) {
          for (int bar_1 = 0; bar_1 <= 99; bar_1++) {
             System.out.println(catalan(bar_1));
          }
       }
   
       public static long catalan(int bar_1) {
          long bar_2 = 1;
          for (int x_3 = 1; x_3 <= bar_1; x_3++) {
             bar_2 *= ((long) bar_1 + x_3) / x_3;
          }
          return bar_2 / (bar_1 + 1);
       }
    }