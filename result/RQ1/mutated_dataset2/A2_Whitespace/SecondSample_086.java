    import java.util.Scanner;   
   
    public class FractionReduction {   
   
        public static void main(String[] args) {   
   
            Scanner scanner = new Scanner(System.in);   
            int numerator = scanner.nextInt();   
            int denominator = scanner.nextInt();   
   
            int gcd = gcd(numerator, denominator);   
   
            numerator /= gcd;   
            denominator /= gcd;   
   
            System.out.println(numerator + "/" + denominator);   
        }   
   
        public static int gcd(int a, int b) {   
            if (b == 0) {   
                return a;   
            }   
            return gcd(b, a % b);   
        }   
    }   


