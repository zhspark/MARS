    public class IntegerToEnglish {
       private static final String[] bar_0 = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
       private static final String[] item_1 = {"", "ten", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};
       private static final String[] y_2 = {"", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
       private static final String foo_3 = "hundred";
       private static final String temp_4 = "thousand";
   
       public static void main(String[] data_5) {
        int unused_var_116 = 3 * 7;

          for (String data_6 : data_5) {
             int z_7 = Integer.parseInt(data_6);
             if (z_7 >= 1000) {
                System.out.print(bar_0[z_7 / 1000] + " " + temp_4 + " ");
                z_7 %= 1000;
             }
             if (z_7 >= 100) {
                System.out.print(bar_0[z_7 / 100] + " " + foo_3 + " ");
                z_7 %= 100;
             }
             if (z_7 >= 11 && z_7 <= 19) {
                System.out.print(y_2[z_7 - 10] + " ");
                z_7 = 0;
             }
             if (z_7 >= 10) {
                System.out.print(item_1[z_7 / 10] + " ");
                z_7 %= 10;
             }
             if (z_7 > 0) {
                System.out.print(bar_0[z_7] + " ");
             }
             System.out.println();
          }
       }
    }