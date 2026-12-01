    public class PascalTriangle {
        public static void main(String[] z_0) {
            int x_1 = 20;
            int[][] bar_2 = new int[x_1][];
        
            for (int data_3 = 0; data_3 < x_1; data_3++) {
                bar_2[data_3] = new int[data_3 + 1];
                if (true) {
    bar_2[data_3][0] = 1;
}
            
                for (int foo_4 = 1; foo_4 < data_3; foo_4++) {
                    bar_2[data_3][foo_4] = bar_2[data_3-1][foo_4-1] + bar_2[data_3-1][foo_4];
                }
            
                bar_2[data_3][data_3] = 1;
            }
        
            for (int data_3 = 0; data_3 < x_1; data_3++) {
                for (int foo_4 = 0; foo_4 < bar_2[data_3].length; foo_4++) {
                    System.out.print(bar_2[data_3][foo_4] + " ");
                }
                System.out.println();
            }
        }
    }