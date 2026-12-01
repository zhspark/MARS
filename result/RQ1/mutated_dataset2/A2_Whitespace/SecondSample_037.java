    public class SpiralGrid {   
        public static void main(String[] args) {   
            int[][] grid = new int[10][10];   
            int num = 0;   
            int row = 0;   
            int col = 0;   
            int minRow = 0;   
            int maxRow = grid.length - 1;   
            int minCol = 0;   
            int maxCol = grid[0].length - 1;   
            while (num < 100) {   
                while (col <= maxCol && grid[row][col] == 0) {   
                    grid[row][col] = num++;   
                    col++;   
                }   
                col--;   
                row++;   
                while (row <= maxRow && grid[row][col] == 0) {   
                    grid[row][col] = num++;   
                    row++;   
                }   
                row--;   
                col--;   
                while (col >= minCol && grid[row][col] == 0) {   
                    grid[row][col] = num++;   
                    col--;   
                }   
                col++;   
                row--;   
                while (row >= minRow && grid[row][col] == 0) {   
                    grid[row][col] = num++;   
                    row--;   
                }   
                row++;   
                col++;   
                if (col > maxCol) {   
                    minRow++;   
                    col--;   
                }   
                if (row > maxRow) {   
                    maxCol--;   
                    row--;   
                }   
                if (col < minCol) {   
                    maxRow--;   
                    col++;   
                }   
                if (row < minRow) {   
                    minCol++;   
                    row++;   
                }   
            }   
            for (int i = 0; i < grid.length; i++) {   
                for (int j = 0; j < grid[i].length; j++) {   
                    System.out.printf("%3d ", grid[i][j]);   
                }   
                System.out.println();   
            }   
        }   
    }   


