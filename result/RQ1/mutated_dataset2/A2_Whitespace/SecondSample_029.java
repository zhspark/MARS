    public class BowlingScorer {   
       public static void main(String[] args) {   
          for (String game : args) {   
             int[] rolls = new int[21];   
             int rollIndex = 0;   
             for (char c : game.toCharArray()) {   
                if (c == 'X') {   
                   rolls[rollIndex++] = 10;   
                   if (rollIndex < 19 && rolls[rollIndex-2] == 10 && rolls[rollIndex-4] ==10) rolls[rollIndex-4] += 10;   
                } else if (c == '/') {   
                   rolls[rollIndex-1] = 10 - rolls[rollIndex-2];   
                } else if (c == '-') {   
                   // do nothing, this is a miss   
                } else if (c == 'F') {   
                   // do nothing, this is a foul   
                } else {   
                   rolls[rollIndex++] = c - '0';   
                }   
             }   
             int score = 0;   
             for (int frame=0; frame<10; frame++) {   
                int frameScore = rolls[frame*2] + rolls[frame*2+1];   
                // check for a spare bonus   
                if (frameScore == 10 && frame < 9) {   
                   frameScore += rolls[frame*2+2];   
                }   
                // check for a strike bonus   
                if (rolls[frame*2] == 10 && frame < 9) {   
                   frameScore += rolls[frame*2+2] + rolls[frame*2+3];   
                } else if (rolls[frame*2] == 10 && frame == 9) {   
                   frameScore += rolls[frame*2+1] + rolls[frame*2+2];   
                }   
                score += frameScore;   
             }   
             System.out.println(score);   
          }   
       }   
    }   


