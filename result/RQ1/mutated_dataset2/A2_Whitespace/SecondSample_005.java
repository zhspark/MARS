    import java.util.Scanner;   
   
    public class PangramChecker {   
        public static void main(String[] args) {   
            Scanner sc = new Scanner(System.in);   
            while(sc.hasNext()) {   
                String sentence = sc.nextLine().toLowerCase();   
                boolean isValidPangram = true;   
                for(char c = 'a'; c <= 'z'; c++) {   
                    if(sentence.indexOf(c) == -1) {   
                        isValidPangram = false;   
                        break;   
                    }   
                }   
                if(isValidPangram) {   
                    System.out.println(sentence);   
                }   
            }   
            sc.close();   
        }   
    }   


