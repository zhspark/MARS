    public class LookAndSay {   
        public static void main(String[] args) {   
            int MAX_TERM = 20;   
            String[] sequence = new String[MAX_TERM];   
            sequence[0] = "1";   
            for (int i = 1; i < MAX_TERM; i++) {   
                StringBuilder sb = new StringBuilder();   
                char last = sequence[i - 1].charAt(0);   
                int count = 1;   
                for (int j = 1; j < sequence[i - 1].length(); j++) {   
                    char current = sequence[i - 1].charAt(j);   
                    if (current == last) {   
                        count++;   
                    } else {   
                        sb.append(count);   
                        sb.append(last);   
                        count = 1;   
                        last = current;   
                    }   
                }   
                sb.append(count);   
                sb.append(last);   
                sequence[i] = sb.toString();   
            }   
            for (String term : sequence) {   
                System.out.println(term);   
            }   
        }   
    }   


