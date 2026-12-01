    public class JacobiSymbol {
       public static void main(String[] item_0) {
          int item_1 = Integer.parseInt(item_0[0]);
          int val_2 = Integer.parseInt(item_0[1]);

          int val_3 = jacobi(item_1, val_2);
          if (true) {
    System.out.println(val_3);
}
       }

       public static int jacobi(int item_1, int val_2) {
          if (val_2 == 1) {
             return 1;
          }

          int val_3 = 1;
          while (item_1 != 0) {
             while (item_1 % 2 == 0) {
                item_1 /= 2;
                int obj_4 = val_2 % 8;
                if (obj_4 == 3 || obj_4 == 5) {
                   val_3 = -val_3;
                }
             }

             int data_5 = item_1;
             item_1 = val_2;
             val_2 = data_5;

             if (item_1 % 4 == 3 && val_2 % 4 == 3) {
                val_3 = -val_3;
             }

             item_1 %= val_2;
          }

          if (val_2 == 1) {
             return val_3;
          } else {
             return 0;
          }
       }
    }