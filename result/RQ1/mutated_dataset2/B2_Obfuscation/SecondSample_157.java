    public class BowlingScore {
      public static void main(String[] z_0) {
        for (String obj_1 : z_0) {
          int[] z_2 = new int[21];
          int val_3 = 0;
          int val_4 = 0;
          boolean bar_5 = true;
          boolean bar_6 = false;
          for (int item_7 = 0; item_7 < obj_1.length(); item_7++) {
            char val_8 = obj_1.charAt(item_7);
            if (val_8 == 'X') {
              int item_9 = 0;
              if (bar_6) {
                item_9 += scoreForChar(obj_1.charAt(item_7+1));
                item_9 += scoreForChar(obj_1.charAt(item_7+2));
              } else {
                item_9 += scoreForChar(obj_1.charAt(item_7+2));
                if (obj_1.charAt(item_7+3) == '/') {
                  item_9 += 10 - scoreForChar(obj_1.charAt(item_7+2));
                } else {
                  item_9 += scoreForChar(obj_1.charAt(item_7+3));
                }
              }
              z_2[val_3++] = 10 + item_9;
              bar_5 = true;
            } else if (val_8 == '/') {
              int item_9 = 0;
              if (bar_6) {
                item_9 += scoreForChar(obj_1.charAt(item_7+1));
              } else {
                item_9 += scoreForChar(obj_1.charAt(item_7+2));
              }
              z_2[val_3++] = 10 + item_9;
              bar_5 = true;
            } else if (val_8 == '-') {
              z_2[val_3++] = 0;
              bar_5 = !bar_5;
            } else if (val_8 == 'F') {
              // Do nothing, foul does not affect score
            } else {
              if (bar_5) {
                z_2[val_3] = scoreForChar(val_8);
              } else {
                z_2[val_3++] += scoreForChar(val_8);
              }
              bar_5 = !bar_5;
            }
            if (val_3 == 20) {
              bar_6 = true;
            }
          }
          for (int item_7 = 0; item_7 < 10; item_7++) {
            val_4 += z_2[item_7*2] + z_2[item_7*2+1];
            if (z_2[item_7*2] + z_2[item_7*2+1] == 10) {
              val_4 += z_2[item_7*2+2];
            }
          }
          System.out.println(val_4);
        }
      }

      public static int scoreForChar(char temp_10) {
        if (temp_10 == 'X' || temp_10 == '/') {
          return 10;
        } else if (temp_10 == '-') {
          return 0;
        } else {
          return val_11.getNumericValue(temp_10);
        }
      }
    }