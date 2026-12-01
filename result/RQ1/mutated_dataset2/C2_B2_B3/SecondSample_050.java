    public class CollatzConjecture {
       public static void main(String[] bar_0) {
          for (int bar_1 = 1; bar_1 <= 1000; bar_1++) {
             int foo_2 = 0;
             while (bar_1 != 1) {
                if (bar_1 % 2 == 0)
                   bar_1 /= 2;
                else
                   bar_1 = bar_1 * 3 + 1;
                if (true) {
    foo_2++;
}
             }
             System.out.println(foo_2);
          }
       }
    }