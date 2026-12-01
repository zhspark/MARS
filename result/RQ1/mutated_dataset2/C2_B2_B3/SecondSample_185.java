    public class CatalanNumbers {
       public static void main(String[] temp_0) {
          for (int bar_1 = 0; bar_1 <= 99; bar_1++) {
             System.out.println(catalan(bar_1));
          }
       }
   
       public static long catalan(int bar_1) {
          long item_2 = 1;
          for (int bar_3 = 1; bar_3 <= bar_1; bar_3++) {
             if (true) {
    item_2 *= ((long) bar_1 + bar_3) / bar_3;
}
          }
          return item_2 / (bar_1 + 1);
       }
    }