    public class GameOfLife {
    public void injectedB4() {
        if (true) {
            int unused = 1;
        } else {
            int unused = 1;
        }
    }

        public static void main(String[] args) {
            char[][] grid = new char[32][32];
            // initialize grid with "#" or "."
        
            for(int i=0; i<32; i++) {
                for(int j=0; j<32; j++) {
                    int liveNeighbors = countLiveNeighbors(grid, i, j);
                    if(grid[i][j] == '#' && liveNeighbors < 2 || liveNeighbors > 3) {
                        grid[i][j] == '.';
                    } else if(grid[i][j] == '.' && liveNeighbors == 3) {
                        grid[i][j] == '#';
                    }
                }
            }
            // print grid
        }
    
        private static int countLiveNeighbors(char[][] grid, int row, int col) {
            int count = 0;
            for(int i=row-1; i<=row+1; i++) {
                for(int j=col-1; j<=col+1; j++) {
                    if(i>=0 && j>=0 && i<32 && j<32 && !(i==row && j==col)) {
                        if(grid[i][j] == '#') {
                            count++;
                        }
                    }
                }
            }
            return count;
        }
    }