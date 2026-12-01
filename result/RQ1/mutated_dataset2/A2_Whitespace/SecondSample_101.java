    public class SpiralNumbers {   
      public static void main(String[] args) {   
        int n = 10;   
        int[][] grid = new int[n][n];   
        int num = 0;   
        int row = 0;   
        int col = 0;   
        int layer = 0;   
        while (num < n * n) {   
          for (int i = col; i < n-layer; i++) {   
            grid[row][i] = num++;   
          }   
          for (int i = row+1; i < n-layer; i++) {   
            grid[i][n-layer-1] = num++;   
          }   
          for (int i = n-layer-2; i >= col; i--) {   
            grid[n-layer-1][i] = num++;   
          }   
          for (int i = n-layer-2; i > row; i--) {   
            grid[i][col] = num++;   
          }   
          layer++;   
          row++;   
          col++;   
        }   
        for (int i = 0; i < n; i++) {   
          for (int j = 0; j < n; j++) {   
            System.out.printf("%2d ", grid[i][j]);   
          }   
          System.out.println();   
        }   
      }   
    }   


