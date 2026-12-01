    public class BowlingScore {
      public static void main(String[] bar_0) {
        for (String item_1 : bar_0) {
          int[] x_2 = new int[21];
          int temp_3 = 0;
          int y_4 = 0;
          boolean bar_5 = true;
          boolean bar_6 = false;
          for (int y_7 = 0; y_7 < item_1.length(); y_7++) {
            char data_8 = item_1.charAt(y_7);
            if (data_8 == 'X') {
              int foo_9 = 0;
              if (bar_6) {
                foo_9 += scoreForChar(item_1.charAt(y_7+1));
                foo_9 += scoreForChar(item_1.charAt(y_7+2));
              } else {
                foo_9 += scoreForChar(item_1.charAt(y_7+2));
                if (item_1.charAt(y_7+3) == '/') {
                  foo_9 += 10 - scoreForChar(item_1.charAt(y_7+2));
                } else {
                  foo_9 += scoreForChar(item_1.charAt(y_7+3));
                }
              }
              x_2[temp_3++] = 10 + foo_9;
              bar_5 = true;
            } else if (data_8 == '/') {
              int foo_9 = 0;
              if (bar_6) {
                foo_9 += scoreForChar(item_1.charAt(y_7+1));
              } else {
                foo_9 += scoreForChar(item_1.charAt(y_7+2));
              }
              x_2[temp_3++] = 10 + foo_9;
              if (true) {
    bar_5 = true;
}
            } else if (data_8 == '-') {
              x_2[temp_3++] = 0;
              bar_5 = !bar_5;
            } else if (data_8 == 'F') {
              // Do nothing, foul does not affect score
            } else {
              if (bar_5) {
                x_2[temp_3] = scoreForChar(data_8);
              } else {
                x_2[temp_3++] += scoreForChar(data_8);
              }
              bar_5 = !bar_5;
            }
            if (temp_3 == 20) {
              bar_6 = true;
            }
          }
          for (int y_7 = 0; y_7 < 10; y_7++) {
            y_4 += x_2[y_7*2] + x_2[y_7*2+1];
            if (x_2[y_7*2] + x_2[y_7*2+1] == 10) {
              y_4 += x_2[y_7*2+2];
            }
          }
          System.out.println(y_4);
        }
      }

      public static int scoreForChar(char x_10) {
        if (x_10 == 'X' || x_10 == '/') {
          return 10;
        } else if (x_10 == '-') {
          return 0;
        } else {
          return z_11.getNumericValue(x_10);
        }
      }
    }