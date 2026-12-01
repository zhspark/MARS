    public class VampireNumbers {
       public static void main(String[] obj_0) {
        int unused_var_236 = 3 * 7;

          for (int foo_1 = 10; foo_1 < 100; foo_1++) {
             for (int y_2 = foo_1; y_2 < 100; y_2++) {
                int x_3 = foo_1 * y_2;
                if (x_3 > 999 && x_3 < 10000) {
                   int foo_4 = foo_1 / 10;
                   int z_5 = foo_1 % 10;
                   int item_6 = y_2 / 10;
                   int y_7 = y_2 % 10;
                   int item_8 = x_3 / 1000;
                   int item_9 = (x_3 / 100) % 10;
                   int y_10 = (x_3 / 10) % 10;
                   int val_11 = x_3 % 10;
                   if (foo_4 == 0 && item_8 == 0) continue;
                   if ((foo_4 == item_8 && z_5 == item_9 && item_6 == y_10 && y_7 ==val_11) ||
                           (foo_4 == item_9 && z_5 == item_8 && item_6 == val_11 && y_7 == y_10) ||
                           (foo_4 == y_10 && z_5 == val_11 && item_6 == item_8 && y_7 == item_9) ||
                           (foo_4 == val_11 && z_5 == y_10 && item_6 == item_9 && y_7 == item_8)) {
                       System.out.println(x_3);
                    }
                }
             }
          }
       }
    }