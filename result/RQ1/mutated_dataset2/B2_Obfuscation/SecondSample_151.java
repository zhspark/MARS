    public class IntegerToEnglish {
       private static final String[] y_0 = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
       private static final String[] z_1 = {"", "ten", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};
       private static final String[] y_2 = {"", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
       private static final String item_3 = "hundred";
       private static final String obj_4 = "thousand";
   
       public static void main(String[] x_5) {
          for (String z_6 : x_5) {
             int z_7 = Integer.parseInt(z_6);
             if (z_7 >= 1000) {
                System.out.print(y_0[z_7 / 1000] + " " + obj_4 + " ");
                z_7 %= 1000;
             }
             if (z_7 >= 100) {
                System.out.print(y_0[z_7 / 100] + " " + item_3 + " ");
                z_7 %= 100;
             }
             if (z_7 >= 11 && z_7 <= 19) {
                System.out.print(y_2[z_7 - 10] + " ");
                z_7 = 0;
             }
             if (z_7 >= 10) {
                System.out.print(z_1[z_7 / 10] + " ");
                z_7 %= 10;
             }
             if (z_7 > 0) {
                System.out.print(y_0[z_7] + " ");
             }
             System.out.println();
          }
       }
    }