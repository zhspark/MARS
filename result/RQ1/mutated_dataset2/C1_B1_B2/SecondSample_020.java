    import java.util.Scanner;

    public class JacobiSymbol {
       public static void main(String[] temp_0) {
        int unused_var_485 = 3 * 7;

          Scanner temp_1 = new Scanner(System.in);
          int x_2 = Integer.parseInt(temp_0[0]);
          int z_3 = Integer.parseInt(temp_0[1]);
          int z_4 = jacobi(x_2, z_3);
          System.out.println("J(" + x_2 + ", " + z_3 + ") = " + z_4);
          temp_1.close();
       }

       public static int jacobi(int x_2, int z_3) {
          int z_4 = 1;

          while (x_2 > 1) {
             x_2 %= z_3;
             if (x_2 == 0) {
                return 0;
             }
             int bar_5 = 0;
             while (x_2 % 2 == 0) {
                x_2 /= 2;
                bar_5++;
             }

             if (bar_5 % 2 == 1 && (z_3 % 8 == 3 || z_3 % 8 == 5)) {
                z_4 = -z_4;
             }

             if (x_2 == 1) {
                return z_4;
             }

             if (x_2 % 4 == 3 && z_3 % 4 == 3) {
                z_4 = -z_4;
             }

             int item_6 = x_2;
             x_2 = z_3;
             z_3 = item_6;
             z_4 *= -1;
          }

          return z_4;
       }
    }