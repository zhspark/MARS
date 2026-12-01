    public class GameOfLife {   
       public static void main(String[] args) {   
          int[][] grid = new int[32][32];   
          //input initial state of the grid   
          for (int i = 0; i < 32; i++) {   
             for (int j = 0; j < 32; j++) {   
                //assuming dead cells are represented by 0, and live cells by 1   
                grid[i][j] = inputGrid[i][j];   
             }   
          }   
          int[][] newGrid = new int[32][32];   
          //iterate through each cell   
          for (int i = 0; i < 32; i++) {   
             for (int j = 0; j < 32; j++) {   
                //count the number of live neighbors   
                int liveNeighbors = 0;   
                for (int x = -1; x <= 1; x++) {   
                   for (int y = -1; y <= 1; y++) {   
                      if (x == 0 && y == 0) {   
                         continue;   
                      }   
                      int row = i + x;   
                      int col = j + y;   
                      if (row < 0 || col<0 || row>=32 || col>=32) {   
                         continue;   
                      }   
                      if (grid[row][col] == 1) {   
                         liveNeighbors++;   
                      }   
                   }   
                }   
                //apply the rules of the game   
                if (grid[i][j] == 1 && (liveNeighbors == 2 || liveNeighbors == 3)) {   
                   newGrid[i][j] = 1; //cell survives   
                } else if (grid[i][j] == 0 && liveNeighbors == 3) {   
                   newGrid[i][j] = 1; //dead cell becomes alive   
                } else {   
                   newGrid[i][j] = 0; //cell dies or stays dead   
                }   
             }   
          }   
          //print the new state of the grid   
          for (int i = 0; i < 32; i++) {   
             for (int j = 0; j < 32; j++) {   
                System.out.print(newGrid[i][j]);   
             }   
             System.out.println();   
          }   
       }   
    }   


