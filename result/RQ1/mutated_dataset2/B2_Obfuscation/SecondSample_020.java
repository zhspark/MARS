    import java.util.Scanner;

    public class JacobiSymbol {
       public static void main(String[] item_0) {
          Scanner x_1 = new Scanner(System.in);
          int bar_2 = Integer.parseInt(item_0[0]);
          int data_3 = Integer.parseInt(item_0[1]);
          int data_4 = jacobi(bar_2, data_3);
          System.out.println("J(" + bar_2 + ", " + data_3 + ") = " + data_4);
          x_1.close();
       }

       public static int jacobi(int bar_2, int data_3) {
          int data_4 = 1;

          while (bar_2 > 1) {
             bar_2 %= data_3;
             if (bar_2 == 0) {
                return 0;
             }
             int obj_5 = 0;
             while (bar_2 % 2 == 0) {
                bar_2 /= 2;
                obj_5++;
             }

             if (obj_5 % 2 == 1 && (data_3 % 8 == 3 || data_3 % 8 == 5)) {
                data_4 = -data_4;
             }

             if (bar_2 == 1) {
                return data_4;
             }

             if (bar_2 % 4 == 3 && data_3 % 4 == 3) {
                data_4 = -data_4;
             }

             int obj_6 = bar_2;
             bar_2 = data_3;
             data_3 = obj_6;
             data_4 *= -1;
          }

          return data_4;
       }
    }