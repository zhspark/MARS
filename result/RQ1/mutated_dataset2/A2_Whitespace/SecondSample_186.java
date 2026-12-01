    public class VanEckSequence {   
        public static void main(String[] args) {   
            int[] vanEck = new int[1000];   
           
            // First term is zero   
            vanEck[0] = 0;   
            System.out.println(vanEck[0]);   
           
            // If last term is new then next term is zero   
            for (int i = 1; i < 1000; i++) {   
                int last = vanEck[i - 1];   
               
                // Find last occurrence of last term   
                int j;   
                for (j = i - 2; j >= 0; j--) {   
                    if (vanEck[j] == last) {   
                        break;   
                    }   
                }   
               
                // If last term is new then next term is zero   
                if (j < 0) {   
                    vanEck[i] = 0;   
                } else {   
                    vanEck[i] = i - j - 1;   
                }   
               
                System.out.println(vanEck[i]);   
            }   
        }   
    }   


