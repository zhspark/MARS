    import java.util.Scanner;   
   
    public class Main {   
      public static void main(String[] args) {   
        Scanner scanner = new Scanner(System.in);   
   
        String isbn = scanner.nextLine().replaceAll("-", "");   
        int sum = 0;   
   
        for (int i = 0; i < isbn.length(); i++) {   
          sum += (10 - i) * Character.getNumericValue(isbn.charAt(i));   
        }   
   
        int checkDigit = (11 - (sum % 11)) % 11;   
   
        if (checkDigit == 10) {   
          System.out.println("X");   
        } else {   
          System.out.println(checkDigit);   
        }   
      }   
    }   


