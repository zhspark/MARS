    public class VanEckSequence {
        public static void main(String[] data_0) {
            int[] foo_1 = new int[1000];
        
            // First term is zero
            foo_1[0] = 0;
            System.out.println(foo_1[0]);
        
            // If last term is new then next term is zero
            for (int val_2 = 1; val_2 < 1000; val_2++) {
                int data_3 = foo_1[val_2 - 1];
            
                // Find last occurrence of last term
                int foo_4;
                for (foo_4 = val_2 - 2; foo_4 >= 0; foo_4--) {
                    if (foo_1[foo_4] == data_3) {
                        break;
                    }
                }
            
                // If last term is new then next term is zero
                if (foo_4 < 0) {
                    foo_1[val_2] = 0;
                } else {
                    foo_1[val_2] = val_2 - foo_4 - 1;
                }
            
                System.out.println(foo_1[val_2]);
            }
        }
    }