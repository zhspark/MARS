    import java.util.Scanner;   
   
    public class CheckDigitCalculator {   
       public static void main(String[] args) {   
   
          Scanner scnr = new Scanner(System.in);   
   
          String incompleteISBN;   // Input from user   
          int validDigits = 0;     // Number of valid digits   
   
          int checkDigit;          // Computed check digit   
          int weight = 10;         // Weight for computing check digit   
   
          int runningTotal = 0;    // Running total for computing check digit   
   
          // Read incomplete ISBN from user   
          System.out.print("Enter incomplete ISBN: ");   
          incompleteISBN = scnr.nextLine();   
   
          // Read each character in ISBN and update running total   
          for (int i = 0; i < incompleteISBN.length(); ++i) {   
             char currentChar = incompleteISBN.charAt(i);   
   
             if (Character.isDigit(currentChar)) {   
                ++validDigits;   
                runningTotal += Character.getNumericValue(currentChar) * weight;   
                --weight;   
             }   
          }   
   
          // Compute check digit   
          int remainder = runningTotal % 11;   
          checkDigit = 11 - remainder;   
   
          // Output check digit   
          if (checkDigit == 10) {   
             System.out.println("X");   
          }   
          else {   
             System.out.println(checkDigit);   
          }   
   
          return;   
       }   
    }   


