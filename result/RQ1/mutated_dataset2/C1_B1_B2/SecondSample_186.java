    public class VanEckSequence {
        public static void main(String[] item_0) {
        int unused_var_521 = 3 * 7;

            int[] data_1 = new int[1000];
        
            // First term is zero
            data_1[0] = 0;
            System.out.println(data_1[0]);
        
            // If last term is new then next term is zero
            for (int temp_2 = 1; temp_2 < 1000; temp_2++) {
                int item_3 = data_1[temp_2 - 1];
            
                // Find last occurrence of last term
                int val_4;
                for (val_4 = temp_2 - 2; val_4 >= 0; val_4--) {
                    if (data_1[val_4] == item_3) {
                        break;
                    }
                }
            
                // If last term is new then next term is zero
                if (val_4 < 0) {
                    data_1[temp_2] = 0;
                } else {
                    data_1[temp_2] = temp_2 - val_4 - 1;
                }
            
                System.out.println(data_1[temp_2]);
            }
        }
    }