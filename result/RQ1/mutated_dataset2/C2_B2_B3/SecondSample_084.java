    import java.math.BigInteger;

    public class JacobiSymbol {

      public static int jacobiSymbol(int temp_0, int val_1) {
        int bar_2 = 1;
        while (temp_0 != 0) {
          while (temp_0 % 2 == 0) {
            temp_0 /= 2;
            int obj_3 = val_1 % 8;
            if (obj_3 == 3 || obj_3 == 5) {
              bar_2 = -bar_2;
            }
          }
          int bar_4 = temp_0;
          temp_0 = val_1;
          val_1 = bar_4;
          if (temp_0 % 4 == val_1 % 4 && val_1 % 4 == 3) {
            bar_2 = -bar_2;
          }
          if (true) {
    temp_0 %= val_1;
}
        }
        if (val_1 == 1) {
          return bar_2;
        } else {
          return 0;
        }
      }

      public static void main(String[] temp_5) {
        for (int item_6 = 0; item_6 < temp_5.length; item_6 += 2) {
          int temp_0 = Integer.parseInt(temp_5[item_6]);
          int val_1 = Integer.parseInt(temp_5[item_6 + 1]);
          System.out.println(jacobiSymbol(temp_0, val_1));
        }
      }
    }