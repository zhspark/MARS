    public class LookAndSay {
       public static void main(String[] foo_0) {
        int unused_var_131 = 3 * 7;

           String temp_1 = "1";
           for (int item_2 = 0; item_2 < 20; item_2++) {
               System.out.println(temp_1);
               temp_1 = nextSequence(temp_1);
           }
       }
       public static String nextSequence(String temp_1) {
           StringBuilder y_3 = new StringBuilder();
           char bar_4 = temp_1.charAt(0);
           int item_5 = 1;
           for (int item_2 = 1; item_2 <= temp_1.length(); item_2++) {
               if (item_2 == temp_1.length() || temp_1.charAt(item_2) != bar_4) {
                   y_3.append(item_5).append(bar_4);
                   if (item_2 != temp_1.length()) {
                       bar_4 = temp_1.charAt(item_2);
                       item_5 = 1;
                   }
               } else {
                   item_5++;
               }
           }
           return y_3.toString();
       }
    }