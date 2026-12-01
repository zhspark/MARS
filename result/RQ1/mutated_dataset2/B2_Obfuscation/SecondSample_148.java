    public class JacobiSymbol {
       public static void main(String[] bar_0) {
          int val_1 = Integer.parseInt(bar_0[0]);
          int obj_2 = Integer.parseInt(bar_0[1]);

          int z_3 = jacobi(val_1, obj_2);
          System.out.println(z_3);
       }

       public static int jacobi(int val_1, int obj_2) {
          if (obj_2 == 1) {
             return 1;
          }

          int z_3 = 1;
          while (val_1 != 0) {
             while (val_1 % 2 == 0) {
                val_1 /= 2;
                int obj_4 = obj_2 % 8;
                if (obj_4 == 3 || obj_4 == 5) {
                   z_3 = -z_3;
                }
             }

             int x_5 = val_1;
             val_1 = obj_2;
             obj_2 = x_5;

             if (val_1 % 4 == 3 && obj_2 % 4 == 3) {
                z_3 = -z_3;
             }

             val_1 %= obj_2;
          }

          if (obj_2 == 1) {
             return z_3;
          } else {
             return 0;
          }
       }
    }