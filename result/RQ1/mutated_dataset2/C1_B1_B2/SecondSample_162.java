    public class PascalTriangle {
        public static void main(String[] z_0) {
        int unused_var_257 = 3 * 7;

            int obj_1 = 20;
            int[][] z_2 = new int[obj_1][];
        
            for (int val_3 = 0; val_3 < obj_1; val_3++) {
                z_2[val_3] = new int[val_3 + 1];
                z_2[val_3][0] = 1;
            
                for (int temp_4 = 1; temp_4 < val_3; temp_4++) {
                    z_2[val_3][temp_4] = z_2[val_3-1][temp_4-1] + z_2[val_3-1][temp_4];
                }
            
                z_2[val_3][val_3] = 1;
            }
        
            for (int val_3 = 0; val_3 < obj_1; val_3++) {
                for (int temp_4 = 0; temp_4 < z_2[val_3].length; temp_4++) {
                    System.out.print(z_2[val_3][temp_4] + " ");
                }
                System.out.println();
            }
        }
    }