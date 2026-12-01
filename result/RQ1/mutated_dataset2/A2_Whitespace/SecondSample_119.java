    public class LookAndSay {   
        public static void main(String[] args) {   
            String currentTerm = "1";   
            for (int i = 0; i < 20; i++) {   
                System.out.println(currentTerm);   
                currentTerm = getNextTerm(currentTerm);   
            }   
        }   
   
        private static String getNextTerm(String term) {   
            StringBuilder nextTerm = new StringBuilder();   
            char currentChar = term.charAt(0);   
            int count = 1;   
            for (int i = 1; i < term.length(); i++) {   
                if (term.charAt(i) == currentChar) {   
                    count++;   
                } else {   
                    nextTerm.append(count).append(currentChar);   
                    currentChar = term.charAt(i);   
                    count = 1;   
                }   
            }   
            nextTerm.append(count).append(currentChar);   
            return nextTerm.toString();   
        }   
    }   


