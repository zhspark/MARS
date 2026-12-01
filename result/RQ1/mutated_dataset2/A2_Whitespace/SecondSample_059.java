    public class GameOfLife {   
        public static void main(String[] args) {   
            char[][] grid = new char[32][32];   
            // fill the grid with initial values   
            for (int i = 0; i < 32; i++) {   
                for (int j = 0; j < 32; j++) {   
                    // assign random value of # or .   
                    grid[i][j] = Math.random() > 0.5 ? '#' : '.';   
                }   
            }   
            // calculate the next state of the grid   
            char[][] nextGrid = new char[32][32];   
            for (int i = 0; i < 32; i++) {   
                for (int j = 0; j < 32; j++) {   
                    int liveNeighbours = countLiveNeighbours(grid, i, j);   
                    if (grid[i][j] == '#' && (liveNeighbours == 2 || liveNeighbours == 3)) {   
                        nextGrid[i][j] = '#';   
                    } else if (grid[i][j] == '.' && liveNeighbours == 3) {   
                        nextGrid[i][j] = '#';   
                    } else {   
                        nextGrid[i][j] = '.';   
                    }   
                }   
            }   
            // output the next state of the grid   
            for (int i = 0; i < 32; i++) {   
                for (int j = 0; j < 32; j++) {   
                    System.out.print(nextGrid[i][j]);   
                }   
                System.out.println();   
            }   
        }   
   
        private static int countLiveNeighbours(char[][] grid, int i, int j) {   
            int count = 0;   
            for (int x = -1; x <= 1; x++) {   
                for (int y = -1; y <= 1; y++) {   
                    int row = i + x;   
                    int col = j + y;   
                    if (row >= 0 && row < 32 && col >= 0 && col < 32 && !(x == 0 && y == 0)) {   
                        count += grid[row][col] == '#' ? 1 : 0;   
                    }   
                }   
            }   
            return count;   
        }   
    }   


