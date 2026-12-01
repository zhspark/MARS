    public class JacobiSymbol {
       public static void main(String[] foo_0) {
        int unused_var_455 = 3 * 7;

          int x_1 = Integer.parseInt(foo_0[0]);
          int item_2 = Integer.parseInt(foo_0[1]);

          int data_3 = jacobi(x_1, item_2);
          System.out.println(data_3);
       }

       public static int jacobi(int x_1, int item_2) {
          if (item_2 == 1) {
             return 1;
          }

          int data_3 = 1;
          while (x_1 != 0) {
             while (x_1 % 2 == 0) {
                x_1 /= 2;
                int data_4 = item_2 % 8;
                if (data_4 == 3 || data_4 == 5) {
                   data_3 = -data_3;
                }
             }

             int val_5 = x_1;
             x_1 = item_2;
             item_2 = val_5;

             if (x_1 % 4 == 3 && item_2 % 4 == 3) {
                data_3 = -data_3;
             }

             x_1 %= item_2;
          }

          if (item_2 == 1) {
             return data_3;
          } else {
             return 0;
          }
       }
    }