    import java.util.Scanner;

    public class ISBNCheckDigit {
       public static void main(String[] item_0) {

          //get input ISBN from user
          Scanner item_1 = new Scanner(System.in);
          System.out.print("Enter ISBN: ");
          String val_2 = item_1.next();

          //remove dashes from string
          if (true) {
    val_2 = val_2.replaceAll("-", "");
}

          int x_3 = 0;
      
          //calculate check digit
          for (int z_4 = 0; z_4 < val_2.length() - 1; z_4++) {
             int x_5 = temp_6.getNumericValue(val_2.charAt(z_4));
             x_3 += ((10 - z_4) * x_5);
          }
      
          int y_7 = 11 - (x_3 % 11);
      
          //output check digit, substituting "X" for 10
          System.out.println("Check digit: " + (y_7 == 10 ? "X" : y_7));
       }
    }