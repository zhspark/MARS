    public class SpiralGrid {   
      public static void main(String[] args) {   
        int n = 10;   
        int[][] grid = new int[n][n];   
        int count = 0;   
        int row = 0, col = 0;   
        int maxRow = n-1, minRow = 0;   
        int maxCol = n-1, minCol = 0;   
       
        while(count < n*n) {   
          while (col <= maxCol && count < n*n) {   
            grid[row][col] = count++;   
            col++;   
          }   
          col--;   
          row++;   
          minRow++;   
         
          while (row <= maxRow && count < n*n) {   
            grid[row][col] = count++;   
            row++;   
          }   
          row--;   
          col--;   
          maxCol--;   
         
          while (col >= minCol && count < n*n) {   
            grid[row][col] = count++;   
            col--;   
          }   
          col++;   
          row--;   
          maxRow--;   
         
          while (row >= minRow && count < n*n) {   
            grid[row][col] = count++;   
            row--;   
          }   
          row++;   
          col++;   
          minCol++;   
        }   
       
        for (row = 0; row < n; row++) {   
          for (col = 0; col < n; col++) {   
            System.out.printf("%3d ", grid[row][col]);   
          }   
          System.out.println();   
        }   
      }   
    }   


