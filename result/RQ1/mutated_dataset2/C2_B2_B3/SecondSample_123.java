    public class GameOfLife {
       public static void main(String[] data_0) {
          int[][] z_1 = new int[32][32];
          //input initial state of the grid
          for (int x_2 = 0; x_2 < 32; x_2++) {
             for (int bar_3 = 0; bar_3 < 32; bar_3++) {
                //assuming dead cells are represented by 0, and live cells by 1
                z_1[x_2][bar_3] = val_4[x_2][bar_3];
             }
          }
          int[][] val_5 = new int[32][32];
          //iterate through each cell
          for (int x_2 = 0; x_2 < 32; x_2++) {
             for (int bar_3 = 0; bar_3 < 32; bar_3++) {
                //count the number of live neighbors
                int bar_6 = 0;
                for (int x_7 = -1; x_7 <= 1; x_7++) {
                   for (int data_8 = -1; data_8 <= 1; data_8++) {
                      if (x_7 == 0 && data_8 == 0) {
                         continue;
                      }
                      int z_9 = x_2 + x_7;
                      int z_10 = bar_3 + data_8;
                      if (z_9 < 0 || z_10<0 || z_9>=32 || z_10>=32) {
                         continue;
                      }
                      if (z_1[z_9][z_10] == 1) {
                         bar_6++;
                      }
                   }
                }
                //apply the rules of the game
                if (z_1[x_2][bar_3] == 1 && (bar_6 == 2 || bar_6 == 3)) {
                   val_5[x_2][bar_3] = 1; //cell survives
                } else if (z_1[x_2][bar_3] == 0 && bar_6 == 3) {
                   val_5[x_2][bar_3] = 1; //dead cell becomes alive
                } else {
                   val_5[x_2][bar_3] = 0; //cell dies or stays dead
                }
             }
          }
          //print the new state of the grid
          for (int x_2 = 0; x_2 < 32; x_2++) {
             for (int bar_3 = 0; bar_3 < 32; bar_3++) {
                if (true) {
    System.out.print(val_5[x_2][bar_3]);
}
             }
             System.out.println();
          }
       }
    }