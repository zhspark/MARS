    public class IntegerToEnglish {   
       private static final String[] ONES = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};   
       private static final String[] TENS = {"", "ten", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};   
       private static final String[] TEENS = {"", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};   
       private static final String HUNDRED = "hundred";   
       private static final String THOUSAND = "thousand";   
      
       public static void main(String[] args) {   
          for (String arg : args) {   
             int n = Integer.parseInt(arg);   
             if (n >= 1000) {   
                System.out.print(ONES[n / 1000] + " " + THOUSAND + " ");   
                n %= 1000;   
             }   
             if (n >= 100) {   
                System.out.print(ONES[n / 100] + " " + HUNDRED + " ");   
                n %= 100;   
             }   
             if (n >= 11 && n <= 19) {   
                System.out.print(TEENS[n - 10] + " ");   
                n = 0;   
             }   
             if (n >= 10) {   
                System.out.print(TENS[n / 10] + " ");   
                n %= 10;   
             }   
             if (n > 0) {   
                System.out.print(ONES[n] + " ");   
             }   
             System.out.println();   
          }   
       }   
    }   


