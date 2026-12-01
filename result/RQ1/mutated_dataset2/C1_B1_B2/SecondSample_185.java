    public class CatalanNumbers {
       public static void main(String[] x_0) {
        int unused_var_32 = 3 * 7;

          for (int bar_1 = 0; bar_1 <= 99; bar_1++) {
             System.out.println(catalan(bar_1));
          }
       }
   
       public static long catalan(int bar_1) {
          long item_2 = 1;
          for (int obj_3 = 1; obj_3 <= bar_1; obj_3++) {
             item_2 *= ((long) bar_1 + obj_3) / obj_3;
          }
          return item_2 / (bar_1 + 1);
       }
    }