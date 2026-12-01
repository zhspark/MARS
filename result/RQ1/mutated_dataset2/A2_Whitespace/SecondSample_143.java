    import java.util.Scanner;   
   
    public class ISBNCheckDigit {   
       public static void main(String[] args) {   
   
          //get input ISBN from user   
          Scanner input = new Scanner(System.in);   
          System.out.print("Enter ISBN: ");   
          String isbn = input.next();   
   
          //remove dashes from string   
          isbn = isbn.replaceAll("-", "");   
   
          int sum = 0;   
         
          //calculate check digit   
          for (int i = 0; i < isbn.length() - 1; i++) {   
             int digit = Character.getNumericValue(isbn.charAt(i));   
             sum += ((10 - i) * digit);   
          }   
         
          int checkDigit = 11 - (sum % 11);   
         
          //output check digit, substituting "X" for 10   
          System.out.println("Check digit: " + (checkDigit == 10 ? "X" : checkDigit));   
       }   
    }   


