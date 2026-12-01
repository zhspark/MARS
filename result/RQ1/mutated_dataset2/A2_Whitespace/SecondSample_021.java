    import java.util.Scanner;   
   
    public class FractionToDecimal {   
       public static void main(String[] args) {   
          Scanner input = new Scanner(System.in);   
          int a, b, q, r;   
          int[] arr = new int[5000];   
          int index = 0;   
          System.out.print("Enter numerator: ");   
          a = input.nextInt();   
          System.out.print("Enter denominator: ");   
          b = input.nextInt();   
          q = a / b;   
          r = a % b;   
          System.out.print(q + ".");   
          while (r != 0 && index < 5000) {   
             arr[index++] = r;   
             q = r * 10 / b;   
             r = r * 10 % b;   
             System.out.print(q);   
             if (r == arr[0]) {   
                System.out.print("(");   
                for (int i = 1; i < index; i++) {   
                   System.out.print(arr[i] * 10 / b);   
                   arr[i] = (arr[i] * 10) % b;   
                }   
                System.out.print(")");   
                break;   
             }   
          }   
       }   
    }   


