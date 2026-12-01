    public class BowlingScorer {
       public static void main(String[] foo_0) {
        int unused_var_188 = 3 * 7;

          for (String item_1 : foo_0) {
             int[] val_2 = new int[21];
             int y_3 = 0;
             for (char temp_4 : item_1.toCharArray()) {
                if (temp_4 == 'X') {
                   val_2[y_3++] = 10;
                   if (y_3 < 19 && val_2[y_3-2] == 10 && val_2[y_3-4] ==10) val_2[y_3-4] += 10;
                } else if (temp_4 == '/') {
                   val_2[y_3-1] = 10 - val_2[y_3-2];
                } else if (temp_4 == '-') {
                   // do nothing, this is a miss
                } else if (temp_4 == 'F') {
                   // do nothing, this is a foul
                } else {
                   val_2[y_3++] = temp_4 - '0';
                }
             }
             int val_5 = 0;
             for (int x_6=0; x_6<10; x_6++) {
                int bar_7 = val_2[x_6*2] + val_2[x_6*2+1];
                // check for a spare bonus
                if (bar_7 == 10 && x_6 < 9) {
                   bar_7 += val_2[x_6*2+2];
                }
                // check for a strike bonus
                if (val_2[x_6*2] == 10 && x_6 < 9) {
                   bar_7 += val_2[x_6*2+2] + val_2[x_6*2+3];
                } else if (val_2[x_6*2] == 10 && x_6 == 9) {
                   bar_7 += val_2[x_6*2+1] + val_2[x_6*2+2];
                }
                val_5 += bar_7;
             }
             System.out.println(val_5);
          }
       }
    }