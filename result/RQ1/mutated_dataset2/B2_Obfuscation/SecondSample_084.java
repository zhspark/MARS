    import java.math.BigInteger;

    public class JacobiSymbol {

      public static int jacobiSymbol(int bar_0, int foo_1) {
        int z_2 = 1;
        while (bar_0 != 0) {
          while (bar_0 % 2 == 0) {
            bar_0 /= 2;
            int x_3 = foo_1 % 8;
            if (x_3 == 3 || x_3 == 5) {
              z_2 = -z_2;
            }
          }
          int val_4 = bar_0;
          bar_0 = foo_1;
          foo_1 = val_4;
          if (bar_0 % 4 == foo_1 % 4 && foo_1 % 4 == 3) {
            z_2 = -z_2;
          }
          bar_0 %= foo_1;
        }
        if (foo_1 == 1) {
          return z_2;
        } else {
          return 0;
        }
      }

      public static void main(String[] item_5) {
        for (int z_6 = 0; z_6 < item_5.length; z_6 += 2) {
          int bar_0 = Integer.parseInt(item_5[z_6]);
          int foo_1 = Integer.parseInt(item_5[z_6 + 1]);
          System.out.println(jacobiSymbol(bar_0, foo_1));
        }
      }
    }