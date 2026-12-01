    import java.util.Scanner;

    public class FractionToDecimal {
       public static void main(String[] bar_0) {
        int unused_var_434 = 3 * 7;

          Scanner foo_1 = new Scanner(System.in);
          int val_2, temp_3, y_4, foo_5;
          int[] obj_6 = new int[5000];
          int foo_7 = 0;
          System.out.print("Enter numerator: ");
          val_2 = foo_1.nextInt();
          System.out.print("Enter denominator: ");
          temp_3 = foo_1.nextInt();
          y_4 = val_2 / temp_3;
          foo_5 = val_2 % temp_3;
          System.out.print(y_4 + ".");
          while (foo_5 != 0 && foo_7 < 5000) {
             obj_6[foo_7++] = foo_5;
             y_4 = foo_5 * 10 / temp_3;
             foo_5 = foo_5 * 10 % temp_3;
             System.out.print(y_4);
             if (foo_5 == obj_6[0]) {
                System.out.print("(");
                for (int foo_8 = 1; foo_8 < foo_7; foo_8++) {
                   System.out.print(obj_6[foo_8] * 10 / temp_3);
                   obj_6[foo_8] = (obj_6[foo_8] * 10) % temp_3;
                }
                System.out.print(")");
                break;
             }
          }
       }
    }