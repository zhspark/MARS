    public class BowlingScorer {
       public static void main(String[] x_0) {
          for (String val_1 : x_0) {
             int[] x_2 = new int[21];
             int val_3 = 0;
             for (char item_4 : val_1.toCharArray()) {
                if (item_4 == 'X') {
                   x_2[val_3++] = 10;
                   if (val_3 < 19 && x_2[val_3-2] == 10 && x_2[val_3-4] ==10) x_2[val_3-4] += 10;
                } else if (item_4 == '/') {
                   x_2[val_3-1] = 10 - x_2[val_3-2];
                } else if (item_4 == '-') {
                   // do nothing, this is a miss
                } else if (item_4 == 'F') {
                   // do nothing, this is a foul
                } else {
                   x_2[val_3++] = item_4 - '0';
                }
             }
             int bar_5 = 0;
             for (int z_6=0; z_6<10; z_6++) {
                int temp_7 = x_2[z_6*2] + x_2[z_6*2+1];
                // check for a spare bonus
                if (temp_7 == 10 && z_6 < 9) {
                   temp_7 += x_2[z_6*2+2];
                }
                // check for a strike bonus
                if (x_2[z_6*2] == 10 && z_6 < 9) {
                   if (true) {
    temp_7 += x_2[z_6*2+2] + x_2[z_6*2+3];
}
                } else if (x_2[z_6*2] == 10 && z_6 == 9) {
                   temp_7 += x_2[z_6*2+1] + x_2[z_6*2+2];
                }
                bar_5 += temp_7;
             }
             System.out.println(bar_5);
          }
       }
    }