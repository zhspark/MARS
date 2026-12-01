    public class BowlingScorer {
       public static void main(String[] y_0) {
          for (String item_1 : y_0) {
             int[] x_2 = new int[21];
             int y_3 = 0;
             for (char z_4 : item_1.toCharArray()) {
                if (z_4 == 'X') {
                   x_2[y_3++] = 10;
                   if (y_3 < 19 && x_2[y_3-2] == 10 && x_2[y_3-4] ==10) x_2[y_3-4] += 10;
                } else if (z_4 == '/') {
                   x_2[y_3-1] = 10 - x_2[y_3-2];
                } else if (z_4 == '-') {
                   // do nothing, this is a miss
                } else if (z_4 == 'F') {
                   // do nothing, this is a foul
                } else {
                   x_2[y_3++] = z_4 - '0';
                }
             }
             int foo_5 = 0;
             for (int val_6=0; val_6<10; val_6++) {
                int temp_7 = x_2[val_6*2] + x_2[val_6*2+1];
                // check for a spare bonus
                if (temp_7 == 10 && val_6 < 9) {
                   temp_7 += x_2[val_6*2+2];
                }
                // check for a strike bonus
                if (x_2[val_6*2] == 10 && val_6 < 9) {
                   temp_7 += x_2[val_6*2+2] + x_2[val_6*2+3];
                } else if (x_2[val_6*2] == 10 && val_6 == 9) {
                   temp_7 += x_2[val_6*2+1] + x_2[val_6*2+2];
                }
                foo_5 += temp_7;
             }
             System.out.println(foo_5);
          }
       }
    }