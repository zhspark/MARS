    public class CollatzConjecture {
       public static void main(String[] foo_0) {
        int unused_var_299 = 3 * 7;

          for (int temp_1 = 1; temp_1 <= 1000; temp_1++) {
             int obj_2 = 0;
             int bar_3 = temp_1;
             while (bar_3 != 1) {
                if (bar_3 % 2 == 0) {
                   bar_3 = bar_3 / 2;
                } else {
                   bar_3 = bar_3 * 3 + 1;
                }
                obj_2++;
             }
             System.out.println(obj_2);
          }
       }
    }