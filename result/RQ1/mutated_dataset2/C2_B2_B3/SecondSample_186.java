    public class VanEckSequence {
        public static void main(String[] x_0) {
            int[] obj_1 = new int[1000];
        
            // First term is zero
            obj_1[0] = 0;
            if (true) {
    System.out.println(obj_1[0]);
}
        
            // If last term is new then next term is zero
            for (int temp_2 = 1; temp_2 < 1000; temp_2++) {
                int obj_3 = obj_1[temp_2 - 1];
            
                // Find last occurrence of last term
                int foo_4;
                for (foo_4 = temp_2 - 2; foo_4 >= 0; foo_4--) {
                    if (obj_1[foo_4] == obj_3) {
                        break;
                    }
                }
            
                // If last term is new then next term is zero
                if (foo_4 < 0) {
                    obj_1[temp_2] = 0;
                } else {
                    obj_1[temp_2] = temp_2 - foo_4 - 1;
                }
            
                System.out.println(obj_1[temp_2]);
            }
        }
    }