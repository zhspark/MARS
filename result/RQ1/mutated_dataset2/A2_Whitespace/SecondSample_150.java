    import java.util.Scanner;   
   
    public class SimplifyFraction {   
       public static void main(String[] args) {   
         
          Scanner input = new Scanner(System.in);   
          int numerator = input.nextInt();   
          int denominator = input.nextInt();   
         
          int gcd = findGCD(numerator, denominator);   
         
          numerator /= gcd;   
          denominator /= gcd;   
         
          System.out.println(numerator + "/" + denominator);   
       }   
      
       public static int findGCD(int num1, int num2) {   
          if(num2 == 0) {   
             return num1;   
          }   
          else {   
             return findGCD(num2, num1 % num2);   
          }   
       }   
    }   


