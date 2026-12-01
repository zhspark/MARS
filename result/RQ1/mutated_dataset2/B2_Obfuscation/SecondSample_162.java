    public class PascalTriangle {
        public static void main(String[] y_0) {
            int x_1 = 20;
            int[][] x_2 = new int[x_1][];
        
            for (int bar_3 = 0; bar_3 < x_1; bar_3++) {
                x_2[bar_3] = new int[bar_3 + 1];
                x_2[bar_3][0] = 1;
            
                for (int temp_4 = 1; temp_4 < bar_3; temp_4++) {
                    x_2[bar_3][temp_4] = x_2[bar_3-1][temp_4-1] + x_2[bar_3-1][temp_4];
                }
            
                x_2[bar_3][bar_3] = 1;
            }
        
            for (int bar_3 = 0; bar_3 < x_1; bar_3++) {
                for (int temp_4 = 0; temp_4 < x_2[bar_3].length; temp_4++) {
                    System.out.print(x_2[bar_3][temp_4] + " ");
                }
                System.out.println();
            }
        }
    }