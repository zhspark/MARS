    public class GameOfLife {
       public static void main(String[] y_0) {
        int unused_var_272 = 3 * 7;

          int[][] data_1 = new int[32][32];
          //input initial state of the grid
          for (int z_2 = 0; z_2 < 32; z_2++) {
             for (int foo_3 = 0; foo_3 < 32; foo_3++) {
                //assuming dead cells are represented by 0, and live cells by 1
                data_1[z_2][foo_3] = temp_4[z_2][foo_3];
             }
          }
          int[][] data_5 = new int[32][32];
          //iterate through each cell
          for (int z_2 = 0; z_2 < 32; z_2++) {
             for (int foo_3 = 0; foo_3 < 32; foo_3++) {
                //count the number of live neighbors
                int data_6 = 0;
                for (int x_7 = -1; x_7 <= 1; x_7++) {
                   for (int data_8 = -1; data_8 <= 1; data_8++) {
                      if (x_7 == 0 && data_8 == 0) {
                         continue;
                      }
                      int temp_9 = z_2 + x_7;
                      int foo_10 = foo_3 + data_8;
                      if (temp_9 < 0 || foo_10<0 || temp_9>=32 || foo_10>=32) {
                         continue;
                      }
                      if (data_1[temp_9][foo_10] == 1) {
                         data_6++;
                      }
                   }
                }
                //apply the rules of the game
                if (data_1[z_2][foo_3] == 1 && (data_6 == 2 || data_6 == 3)) {
                   data_5[z_2][foo_3] = 1; //cell survives
                } else if (data_1[z_2][foo_3] == 0 && data_6 == 3) {
                   data_5[z_2][foo_3] = 1; //dead cell becomes alive
                } else {
                   data_5[z_2][foo_3] = 0; //cell dies or stays dead
                }
             }
          }
          //print the new state of the grid
          for (int z_2 = 0; z_2 < 32; z_2++) {
             for (int foo_3 = 0; foo_3 < 32; foo_3++) {
                System.out.print(data_5[z_2][foo_3]);
             }
             System.out.println();
          }
       }
    }