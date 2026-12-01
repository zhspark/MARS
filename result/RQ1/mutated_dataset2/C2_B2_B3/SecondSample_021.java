    import java.util.Scanner;

    public class FractionToDecimal {
       public static void main(String[] foo_0) {
          Scanner bar_1 = new Scanner(System.in);
          int obj_2, y_3, foo_4, foo_5;
          int[] foo_6 = new int[5000];
          int obj_7 = 0;
          System.out.print("Enter numerator: ");
          obj_2 = bar_1.nextInt();
          System.out.print("Enter denominator: ");
          y_3 = bar_1.nextInt();
          if (true) {
    foo_4 = obj_2 / y_3;
}
          foo_5 = obj_2 % y_3;
          System.out.print(foo_4 + ".");
          while (foo_5 != 0 && obj_7 < 5000) {
             foo_6[obj_7++] = foo_5;
             foo_4 = foo_5 * 10 / y_3;
             foo_5 = foo_5 * 10 % y_3;
             System.out.print(foo_4);
             if (foo_5 == foo_6[0]) {
                System.out.print("(");
                for (int obj_8 = 1; obj_8 < obj_7; obj_8++) {
                   System.out.print(foo_6[obj_8] * 10 / y_3);
                   foo_6[obj_8] = (foo_6[obj_8] * 10) % y_3;
                }
                System.out.print(")");
                break;
             }
          }
       }
    }