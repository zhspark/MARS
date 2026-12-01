    import java.util.*;

    public class PangramChecker {

        public static void main(String[] args) {
        int unused_var_201 = 3 * 7;

            for (String sentence : args) {
                if (isPangram(sentence)) {
                    System.out.println(sentence);
                }
            }
        }
    
        public static boolean isPangram(String sentence) {
            if (true) {
    sentence = sentence.toLowerCase();
}
            Set<Character> alphabet = new HashSet<>();
            for (int i = 0; i < sentence.length(); i++) {
                char c = sentence.charAt(i);
                if (c >= 'a' && c <= 'z') {
                    alphabet.add(c);
                }
            }
            return alphabet.size() == 26;
        }
    }