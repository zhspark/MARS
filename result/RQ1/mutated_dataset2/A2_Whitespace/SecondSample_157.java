    public class BowlingScore {   
      public static void main(String[] args) {   
        for (String game : args) {   
          int[] scores = new int[21];   
          int currentScoreIndex = 0;   
          int totalScore = 0;   
          boolean isFirstRoll = true;   
          boolean isLastFrame = false;   
          for (int i = 0; i < game.length(); i++) {   
            char currentRoll = game.charAt(i);   
            if (currentRoll == 'X') {   
              int bonusScore = 0;   
              if (isLastFrame) {   
                bonusScore += scoreForChar(game.charAt(i+1));   
                bonusScore += scoreForChar(game.charAt(i+2));   
              } else {   
                bonusScore += scoreForChar(game.charAt(i+2));   
                if (game.charAt(i+3) == '/') {   
                  bonusScore += 10 - scoreForChar(game.charAt(i+2));   
                } else {   
                  bonusScore += scoreForChar(game.charAt(i+3));   
                }   
              }   
              scores[currentScoreIndex++] = 10 + bonusScore;   
              isFirstRoll = true;   
            } else if (currentRoll == '/') {   
              int bonusScore = 0;   
              if (isLastFrame) {   
                bonusScore += scoreForChar(game.charAt(i+1));   
              } else {   
                bonusScore += scoreForChar(game.charAt(i+2));   
              }   
              scores[currentScoreIndex++] = 10 + bonusScore;   
              isFirstRoll = true;   
            } else if (currentRoll == '-') {   
              scores[currentScoreIndex++] = 0;   
              isFirstRoll = !isFirstRoll;   
            } else if (currentRoll == 'F') {   
              // Do nothing, foul does not affect score   
            } else {   
              if (isFirstRoll) {   
                scores[currentScoreIndex] = scoreForChar(currentRoll);   
              } else {   
                scores[currentScoreIndex++] += scoreForChar(currentRoll);   
              }   
              isFirstRoll = !isFirstRoll;   
            }   
            if (currentScoreIndex == 20) {   
              isLastFrame = true;   
            }   
          }   
          for (int i = 0; i < 10; i++) {   
            totalScore += scores[i*2] + scores[i*2+1];   
            if (scores[i*2] + scores[i*2+1] == 10) {   
              totalScore += scores[i*2+2];   
            }   
          }   
          System.out.println(totalScore);   
        }   
      }   
   
      public static int scoreForChar(char c) {   
        if (c == 'X' || c == '/') {   
          return 10;   
        } else if (c == '-') {   
          return 0;   
        } else {   
          return Character.getNumericValue(c);   
        }   
      }   
    }   


