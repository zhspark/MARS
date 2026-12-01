    public class LookAndSay {
       public static void main(String[] bar_0) {
           String z_1 = "1";
           for (int item_2 = 0; item_2 < 20; item_2++) {
               System.out.println(z_1);
               z_1 = nextSequence(z_1);
           }
       }
       public static String nextSequence(String z_1) {
           StringBuilder val_3 = new StringBuilder();
           char bar_4 = z_1.charAt(0);
           int obj_5 = 1;
           for (int item_2 = 1; item_2 <= z_1.length(); item_2++) {
               if (item_2 == z_1.length() || z_1.charAt(item_2) != bar_4) {
                   val_3.append(obj_5).append(bar_4);
                   if (item_2 != z_1.length()) {
                       bar_4 = z_1.charAt(item_2);
                       obj_5 = 1;
                   }
               } else {
                   obj_5++;
               }
           }
           return val_3.toString();
       }
    }