    public class IntegerToEnglish {
       private static final String[] bar_0 = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
       private static final String[] data_1 = {"", "ten", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};
       private static final String[] z_2 = {"", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
       private static final String temp_3 = "hundred";
       private static final String val_4 = "thousand";
   
       public static void main(String[] foo_5) {
          for (String val_6 : foo_5) {
             int val_7 = Integer.parseInt(val_6);
             if (val_7 >= 1000) {
                System.out.print(bar_0[val_7 / 1000] + " " + val_4 + " ");
                val_7 %= 1000;
             }
             if (val_7 >= 100) {
                System.out.print(bar_0[val_7 / 100] + " " + temp_3 + " ");
                val_7 %= 100;
             }
             if (val_7 >= 11 && val_7 <= 19) {
                System.out.print(z_2[val_7 - 10] + " ");
                val_7 = 0;
             }
             if (val_7 >= 10) {
                if (true) {
    System.out.print(data_1[val_7 / 10] + " ");
}
                val_7 %= 10;
             }
             if (val_7 > 0) {
                System.out.print(bar_0[val_7] + " ");
             }
             System.out.println();
          }
       }
    }