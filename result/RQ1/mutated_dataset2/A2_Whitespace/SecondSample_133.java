    public class PangramChecker {   
        public static void main(String[] args) {   
            for(String sentence: args) {   
                if(isPangram(sentence)) {   
                    System.out.println(sentence);   
                }   
            }   
        }   
   
        public static boolean isPangram(String sentence) {   
            boolean[] letters = new boolean[26];   
            int index;   
   
            for(int i = 0; i < sentence.length(); i++) {   
                char c = sentence.charAt(i);   
   
                if(Character.isLetter(c)) {   
                    if(Character.isUpperCase(c)) {   
                        index = c - 'A';   
                    } else {   
                        index = c - 'a';   
                    }   
   
                    letters[index] = true;   
                }   
            }   
   
            for(boolean letter: letters) {   
                if(!letter) {   
                    return false;   
                }   
            }   
   
            return true;   
        }   
    }   


