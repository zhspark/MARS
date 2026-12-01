    public class PascalTriangle {   
        public static void main(String[] args) {   
            int numRows = 20;   
            int[][] triangle = new int[numRows][];   
           
            for (int i = 0; i < numRows; i++) {   
                triangle[i] = new int[i + 1];   
                triangle[i][0] = 1;   
               
                for (int j = 1; j < i; j++) {   
                    triangle[i][j] = triangle[i-1][j-1] + triangle[i-1][j];   
                }   
               
                triangle[i][i] = 1;   
            }   
           
            for (int i = 0; i < numRows; i++) {   
                for (int j = 0; j < triangle[i].length; j++) {   
                    System.out.print(triangle[i][j] + " ");   
                }   
                System.out.println();   
            }   
        }   
    }   


