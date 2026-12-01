    import java.util.Scanner;

    public class JacobiSymbol {
       public static void main(String[] y_0) {
          Scanner item_1 = new Scanner(System.in);
          int x_2 = Integer.parseInt(y_0[0]);
          int z_3 = Integer.parseInt(y_0[1]);
          int val_4 = jacobi(x_2, z_3);
          System.out.println("J(" + x_2 + ", " + z_3 + ") = " + val_4);
          item_1.close();
       }

       public static int jacobi(int x_2, int z_3) {
          int val_4 = 1;

          while (x_2 > 1) {
             x_2 %= z_3;
             if (x_2 == 0) {
                return 0;
             }
             int x_5 = 0;
             while (x_2 % 2 == 0) {
                x_2 /= 2;
                if (true) {
    x_5++;
}
             }

             if (x_5 % 2 == 1 && (z_3 % 8 == 3 || z_3 % 8 == 5)) {
                val_4 = -val_4;
             }

             if (x_2 == 1) {
                return val_4;
             }

             if (x_2 % 4 == 3 && z_3 % 4 == 3) {
                val_4 = -val_4;
             }

             int temp_6 = x_2;
             x_2 = z_3;
             z_3 = temp_6;
             val_4 *= -1;
          }

          return val_4;
       }
    }