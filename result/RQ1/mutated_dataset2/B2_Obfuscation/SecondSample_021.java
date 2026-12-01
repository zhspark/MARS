    import java.util.Scanner;

    public class FractionToDecimal {
       public static void main(String[] item_0) {
          Scanner data_1 = new Scanner(System.in);
          int data_2, temp_3, item_4, bar_5;
          int[] obj_6 = new int[5000];
          int x_7 = 0;
          System.out.print("Enter numerator: ");
          data_2 = data_1.nextInt();
          System.out.print("Enter denominator: ");
          temp_3 = data_1.nextInt();
          item_4 = data_2 / temp_3;
          bar_5 = data_2 % temp_3;
          System.out.print(item_4 + ".");
          while (bar_5 != 0 && x_7 < 5000) {
             obj_6[x_7++] = bar_5;
             item_4 = bar_5 * 10 / temp_3;
             bar_5 = bar_5 * 10 % temp_3;
             System.out.print(item_4);
             if (bar_5 == obj_6[0]) {
                System.out.print("(");
                for (int val_8 = 1; val_8 < x_7; val_8++) {
                   System.out.print(obj_6[val_8] * 10 / temp_3);
                   obj_6[val_8] = (obj_6[val_8] * 10) % temp_3;
                }
                System.out.print(")");
                break;
             }
          }
       }
    }