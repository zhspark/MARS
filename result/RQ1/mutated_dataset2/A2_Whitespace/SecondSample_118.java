    import java.util.Scanner;   
   
    public class LevenshteinDistance {   
       
        public static void main(String[] args) {   
            Scanner scanner = new Scanner(System.in);   
           
            while(scanner.hasNextLine()) {   
                String[] words = scanner.nextLine().split(" ");   
                int distance = calculateLevenshtein(words[0], words[1]);   
                System.out.println(distance);   
            }   
           
            scanner.close();   
        }   
       
        public static int calculateLevenshtein(String s1, String s2) {   
            int[][] distances = new int[s1.length() + 1][s2.length() + 1];   
           
            for(int i = 0; i <= s1.length(); i++) {   
                distances[i][0] = i;   
            }   
           
            for(int j = 0; j <= s2.length(); j++) {   
                distances[0][j] = j;   
            }   
           
            for(int i = 1; i <= s1.length(); i++) {   
                for(int j = 1; j <= s2.length(); j++) {   
                    int substitutionCost = s1.charAt(i - 1) == s2.charAt(j - 1) ? 0 : 1;   
                    distances[i][j] = Math.min(distances[i - 1][j] + 1,    
                        Math.min(distances[i][j - 1] + 1, distances[i - 1][j - 1] + substitutionCost));   
                }   
            }   
           
            return distances[s1.length()][s2.length()];   
        }   
    }   


