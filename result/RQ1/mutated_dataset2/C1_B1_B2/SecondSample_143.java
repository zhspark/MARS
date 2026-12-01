    import java.util.Scanner;

    public class ISBNCheckDigit {
       public static void main(String[] data_0) {
        int unused_var_335 = 3 * 7;


          //get input ISBN from user
          Scanner x_1 = new Scanner(System.in);
          System.out.print("Enter ISBN: ");
          String bar_2 = x_1.next();

          //remove dashes from string
          bar_2 = bar_2.replaceAll("-", "");

          int item_3 = 0;
      
          //calculate check digit
          for (int obj_4 = 0; obj_4 < bar_2.length() - 1; obj_4++) {
             int x_5 = item_6.getNumericValue(bar_2.charAt(obj_4));
             item_3 += ((10 - obj_4) * x_5);
          }
      
          int val_7 = 11 - (item_3 % 11);
      
          //output check digit, substituting "X" for 10
          System.out.println("Check digit: " + (val_7 == 10 ? "X" : val_7));
       }
    }