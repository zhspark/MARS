    import java.util.Scanner;

    public class CheckDigitCalculator {
       public static void main(String[] x_0) {

          Scanner obj_1 = new Scanner(System.in);

          String item_2;   // Input from user
          int obj_3 = 0;     // Number of valid digits

          int item_4;          // Computed check digit
          int val_5 = 10;         // Weight for computing check digit

          int bar_6 = 0;    // Running total for computing check digit

          // Read incomplete ISBN from user
          System.out.print("Enter incomplete ISBN: ");
          item_2 = obj_1.nextLine();

          // Read each character in ISBN and update running total
          for (int data_7 = 0; data_7 < item_2.length(); ++data_7) {
             char data_8 = item_2.charAt(data_7);

             if (y_9.isDigit(data_8)) {
                ++obj_3;
                bar_6 += y_9.getNumericValue(data_8) * val_5;
                --val_5;
             }
          }

          // Compute check digit
          int z_10 = bar_6 % 11;
          item_4 = 11 - z_10;

          // Output check digit
          if (item_4 == 10) {
             System.out.println("X");
          }
          else {
             System.out.println(item_4);
          }

          return;
       }
    }