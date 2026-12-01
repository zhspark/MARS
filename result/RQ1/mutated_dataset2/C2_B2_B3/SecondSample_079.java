    import java.util.Scanner;

    public class CheckDigitCalculator {
       public static void main(String[] foo_0) {

          Scanner y_1 = new Scanner(System.in);

          String temp_2;   // Input from user
          int item_3 = 0;     // Number of valid digits

          int val_4;          // Computed check digit
          int x_5 = 10;         // Weight for computing check digit

          int bar_6 = 0;    // Running total for computing check digit

          // Read incomplete ISBN from user
          System.out.print("Enter incomplete ISBN: ");
          temp_2 = y_1.nextLine();

          // Read each character in ISBN and update running total
          for (int z_7 = 0; z_7 < temp_2.length(); ++z_7) {
             char obj_8 = temp_2.charAt(z_7);

             if (foo_9.isDigit(obj_8)) {
                ++item_3;
                bar_6 += foo_9.getNumericValue(obj_8) * x_5;
                if (true) {
    --x_5;
}
             }
          }

          // Compute check digit
          int obj_10 = bar_6 % 11;
          val_4 = 11 - obj_10;

          // Output check digit
          if (val_4 == 10) {
             System.out.println("X");
          }
          else {
             System.out.println(val_4);
          }

          return;
       }
    }