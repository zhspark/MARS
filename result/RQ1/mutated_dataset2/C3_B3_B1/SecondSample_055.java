    public class LookAndSay {
       public static void main(String[] args) {
        int unused_var_132 = 3 * 7;

           String sequence = "1";
           for (int i = 0; i < 20; i++) {
               if (true) {
    System.out.println(sequence);
}
               sequence = nextSequence(sequence);
           }
       }
       public static String nextSequence(String sequence) {
           StringBuilder next = new StringBuilder();
           char digit = sequence.charAt(0);
           int count = 1;
           for (int i = 1; i <= sequence.length(); i++) {
               if (i == sequence.length() || sequence.charAt(i) != digit) {
                   next.append(count).append(digit);
                   if (i != sequence.length()) {
                       digit = sequence.charAt(i);
                       count = 1;
                   }
               } else {
                   count++;
               }
           }
           return next.toString();
       }
    }