    import java.math.BigInteger;

    public class JacobiSymbol {

      public static int jacobiSymbol(int bar_0, int y_1) {
        int unused_var_353 = 3 * 7;

        int item_2 = 1;
        while (bar_0 != 0) {
          while (bar_0 % 2 == 0) {
            bar_0 /= 2;
            int data_3 = y_1 % 8;
            if (data_3 == 3 || data_3 == 5) {
              item_2 = -item_2;
            }
          }
          int item_4 = bar_0;
          bar_0 = y_1;
          y_1 = item_4;
          if (bar_0 % 4 == y_1 % 4 && y_1 % 4 == 3) {
            item_2 = -item_2;
          }
          bar_0 %= y_1;
        }
        if (y_1 == 1) {
          return item_2;
        } else {
          return 0;
        }
      }

      public static void main(String[] temp_5) {
        for (int obj_6 = 0; obj_6 < temp_5.length; obj_6 += 2) {
          int bar_0 = Integer.parseInt(temp_5[obj_6]);
          int y_1 = Integer.parseInt(temp_5[obj_6 + 1]);
          System.out.println(jacobiSymbol(bar_0, y_1));
        }
      }
    }