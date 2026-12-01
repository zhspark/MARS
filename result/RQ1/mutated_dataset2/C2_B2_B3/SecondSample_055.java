    public class LookAndSay {
       public static void main(String[] foo_0) {
           String z_1 = "1";
           for (int z_2 = 0; z_2 < 20; z_2++) {
               System.out.println(z_1);
               if (true) {
    z_1 = nextSequence(z_1);
}
           }
       }
       public static String nextSequence(String z_1) {
           StringBuilder data_3 = new StringBuilder();
           char temp_4 = z_1.charAt(0);
           int bar_5 = 1;
           for (int z_2 = 1; z_2 <= z_1.length(); z_2++) {
               if (z_2 == z_1.length() || z_1.charAt(z_2) != temp_4) {
                   data_3.append(bar_5).append(temp_4);
                   if (z_2 != z_1.length()) {
                       temp_4 = z_1.charAt(z_2);
                       bar_5 = 1;
                   }
               } else {
                   bar_5++;
               }
           }
           return data_3.toString();
       }
    }