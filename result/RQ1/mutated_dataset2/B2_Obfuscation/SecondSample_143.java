    import java.util.Scanner;

    public class ISBNCheckDigit {
       public static void main(String[] y_0) {

          //get input ISBN from user
          Scanner temp_1 = new Scanner(System.in);
          System.out.print("Enter ISBN: ");
          String foo_2 = temp_1.next();

          //remove dashes from string
          foo_2 = foo_2.replaceAll("-", "");

          int item_3 = 0;
      
          //calculate check digit
          for (int bar_4 = 0; bar_4 < foo_2.length() - 1; bar_4++) {
             int bar_5 = temp_6.getNumericValue(foo_2.charAt(bar_4));
             item_3 += ((10 - bar_4) * bar_5);
          }
      
          int y_7 = 11 - (item_3 % 11);
      
          //output check digit, substituting "X" for 10
          System.out.println("Check digit: " + (y_7 == 10 ? "X" : y_7));
       }
    }