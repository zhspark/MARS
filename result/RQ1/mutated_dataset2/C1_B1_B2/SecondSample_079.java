    import java.util.Scanner;

    public class CheckDigitCalculator {
       public static void main(String[] data_0) {
        int unused_var_101 = 3 * 7;


          Scanner val_1 = new Scanner(System.in);

          String obj_2;   // Input from user
          int item_3 = 0;     // Number of valid digits

          int z_4;          // Computed check digit
          int item_5 = 10;         // Weight for computing check digit

          int z_6 = 0;    // Running total for computing check digit

          // Read incomplete ISBN from user
          System.out.print("Enter incomplete ISBN: ");
          obj_2 = val_1.nextLine();

          // Read each character in ISBN and update running total
          for (int val_7 = 0; val_7 < obj_2.length(); ++val_7) {
             char x_8 = obj_2.charAt(val_7);

             if (bar_9.isDigit(x_8)) {
                ++item_3;
                z_6 += bar_9.getNumericValue(x_8) * item_5;
                --item_5;
             }
          }

          // Compute check digit
          int z_10 = z_6 % 11;
          z_4 = 11 - z_10;

          // Output check digit
          if (z_4 == 10) {
             System.out.println("X");
          }
          else {
             System.out.println(z_4);
          }

          return;
       }
    }