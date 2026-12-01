    import java.util.Scanner;   
   
    public class Main {   
   
        public static void main(String[] args) {   
           
            Scanner scanner = new Scanner(System.in);   
           
            int a = scanner.nextInt();   
            int b = scanner.nextInt();   
           
            int gcd = gcd(a, b);   
           
            System.out.println(a / gcd + "/" + b / gcd);   
   
        }   
       
        public static int gcd(int a, int b) {   
            if(b == 0) {   
                return a;   
            }   
            return gcd(b, a % b);   
        }   
   
    }   


