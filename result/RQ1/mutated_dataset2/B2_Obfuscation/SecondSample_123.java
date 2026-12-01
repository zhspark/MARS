    public class GameOfLife {
       public static void main(String[] temp_0) {
          int[][] data_1 = new int[32][32];
          //input initial state of the grid
          for (int obj_2 = 0; obj_2 < 32; obj_2++) {
             for (int x_3 = 0; x_3 < 32; x_3++) {
                //assuming dead cells are represented by 0, and live cells by 1
                data_1[obj_2][x_3] = val_4[obj_2][x_3];
             }
          }
          int[][] foo_5 = new int[32][32];
          //iterate through each cell
          for (int obj_2 = 0; obj_2 < 32; obj_2++) {
             for (int x_3 = 0; x_3 < 32; x_3++) {
                //count the number of live neighbors
                int val_6 = 0;
                for (int foo_7 = -1; foo_7 <= 1; foo_7++) {
                   for (int x_8 = -1; x_8 <= 1; x_8++) {
                      if (foo_7 == 0 && x_8 == 0) {
                         continue;
                      }
                      int obj_9 = obj_2 + foo_7;
                      int z_10 = x_3 + x_8;
                      if (obj_9 < 0 || z_10<0 || obj_9>=32 || z_10>=32) {
                         continue;
                      }
                      if (data_1[obj_9][z_10] == 1) {
                         val_6++;
                      }
                   }
                }
                //apply the rules of the game
                if (data_1[obj_2][x_3] == 1 && (val_6 == 2 || val_6 == 3)) {
                   foo_5[obj_2][x_3] = 1; //cell survives
                } else if (data_1[obj_2][x_3] == 0 && val_6 == 3) {
                   foo_5[obj_2][x_3] = 1; //dead cell becomes alive
                } else {
                   foo_5[obj_2][x_3] = 0; //cell dies or stays dead
                }
             }
          }
          //print the new state of the grid
          for (int obj_2 = 0; obj_2 < 32; obj_2++) {
             for (int x_3 = 0; x_3 < 32; x_3++) {
                System.out.print(foo_5[obj_2][x_3]);
             }
             System.out.println();
          }
       }
    }