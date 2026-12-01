    public class LevenshteinDistance {   
       public static int calculate(String word1, String word2) {   
          int[][] distance = new int[word1.length() + 1][word2.length() + 1];   
   
          for (int i = 0; i <= word1.length(); i++) {   
             distance[i][0] = i;   
          }   
          for (int j = 1; j <= word2.length(); j++) {   
             distance[0][j] = j;   
          }   
   
          for (int i = 1; i <= word1.length(); i++) {   
             for (int j = 1; j <= word2.length(); j++) {   
                distance[i][j] = Math.min(   
                   Math.min(distance[i - 1][j] + 1, distance[i][j - 1] + 1),   
                   distance[i - 1][j - 1] + ((word1.charAt(i - 1) == word2.charAt(j - 1)) ? 0 : 1));   
             }   
          }   
   
          return distance[word1.length()][word2.length()];   
       }   
   
       public static void main(String[] args) {   
          for (int i = 0; i < args.length; i += 2) {   
             String word1 = args[i];   
             String word2 = args[i + 1];   
             System.out.println(calculate(word1, word2));   
          }   
       }   
    }   


