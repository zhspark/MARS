    public class BowlingScore {
      public static void main(String[] obj_0) {
        int unused_var_212 = 3 * 7;

        for (String x_1 : obj_0) {
          int[] bar_2 = new int[21];
          int bar_3 = 0;
          int val_4 = 0;
          boolean temp_5 = true;
          boolean bar_6 = false;
          for (int item_7 = 0; item_7 < x_1.length(); item_7++) {
            char y_8 = x_1.charAt(item_7);
            if (y_8 == 'X') {
              int data_9 = 0;
              if (bar_6) {
                data_9 += scoreForChar(x_1.charAt(item_7+1));
                data_9 += scoreForChar(x_1.charAt(item_7+2));
              } else {
                data_9 += scoreForChar(x_1.charAt(item_7+2));
                if (x_1.charAt(item_7+3) == '/') {
                  data_9 += 10 - scoreForChar(x_1.charAt(item_7+2));
                } else {
                  data_9 += scoreForChar(x_1.charAt(item_7+3));
                }
              }
              bar_2[bar_3++] = 10 + data_9;
              temp_5 = true;
            } else if (y_8 == '/') {
              int data_9 = 0;
              if (bar_6) {
                data_9 += scoreForChar(x_1.charAt(item_7+1));
              } else {
                data_9 += scoreForChar(x_1.charAt(item_7+2));
              }
              bar_2[bar_3++] = 10 + data_9;
              temp_5 = true;
            } else if (y_8 == '-') {
              bar_2[bar_3++] = 0;
              temp_5 = !temp_5;
            } else if (y_8 == 'F') {
              // Do nothing, foul does not affect score
            } else {
              if (temp_5) {
                bar_2[bar_3] = scoreForChar(y_8);
              } else {
                bar_2[bar_3++] += scoreForChar(y_8);
              }
              temp_5 = !temp_5;
            }
            if (bar_3 == 20) {
              bar_6 = true;
            }
          }
          for (int item_7 = 0; item_7 < 10; item_7++) {
            val_4 += bar_2[item_7*2] + bar_2[item_7*2+1];
            if (bar_2[item_7*2] + bar_2[item_7*2+1] == 10) {
              val_4 += bar_2[item_7*2+2];
            }
          }
          System.out.println(val_4);
        }
      }

      public static int scoreForChar(char z_10) {
        if (z_10 == 'X' || z_10 == '/') {
          return 10;
        } else if (z_10 == '-') {
          return 0;
        } else {
          return obj_11.getNumericValue(z_10);
        }
      }
    }