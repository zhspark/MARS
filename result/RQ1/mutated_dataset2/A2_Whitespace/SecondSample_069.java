    import java.util.*;   
   
    public class PangramChecker {   
   
        public static void main(String[] args) {   
            for (String sentence : args) {   
                if (isPangram(sentence)) {   
                    System.out.println(sentence);   
                }   
            }   
        }   
       
        public static boolean isPangram(String sentence) {   
            sentence = sentence.toLowerCase();   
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


