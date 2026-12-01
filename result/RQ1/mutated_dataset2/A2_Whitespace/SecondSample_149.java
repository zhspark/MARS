    import java.util.Scanner;   
   
    public class FractionToDecimal {   
       public static void main(String[] args) {   
           Scanner sc = new Scanner(System.in);   
           int t = sc.nextInt();   
           while(t-->0){   
               int a = sc.nextInt();   
               int b = sc.nextInt();   
               System.out.println(a/b + convertToDecimal(a%b, b));   
           }   
           sc.close();   
       }   
   
       private static String convertToDecimal(int numerator, int denominator) {   
           StringBuilder sb = new StringBuilder("");   
           int rem = numerator;   
           int cnt = 0;   
           while (rem != 0 && cnt < 1000) {   
               rem *= 10;   
               sb.append(rem / denominator);   
               rem = rem % denominator;   
               cnt++;   
           }   
           if (rem == 0)   
               return "." + sb.toString();   
           else   
               return "." + sb.toString() + "(" + getRepeatingPart(numerator, denominator) + ")";   
       }   
   
       private static String getRepeatingPart(int numerator, int denominator) {   
           StringBuilder sb = new StringBuilder("");   
           int rem = numerator % denominator;   
           int cnt = 0;   
           int[] remList = new int[5001];   
           while (rem != 0 && cnt < 5000) {   
               rem *= 10;   
               remList[cnt] = rem;   
               rem = rem % denominator;   
               cnt++;   
           }   
           for (int i = 0; i < 5000; i++) {   
               if (remList[i] == remList[cnt]) {   
                   for (int j = i; j < cnt; j++) {   
                       sb.append(remList[j] / denominator);   
                   }   
                   break;   
               }   
           }   
           return sb.toString();   
       }   
    }   


