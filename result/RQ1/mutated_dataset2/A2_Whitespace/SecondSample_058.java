    public class VanEckSequence {   
        public static void main(String[] args) {   
            int[] sequence = new int[1000];   
            sequence[0] = 0;   
   
            for (int i = 1; i < 1000; i++) {   
                boolean isNew = true;   
                for (int j = i - 2; j >= 0; j--) {   
                    if (sequence[i - 1] == sequence[j]) {   
                        sequence[i] = i - j - 1;   
                        isNew = false;   
                        break;   
                    }   
                }   
                if (isNew) {   
                    sequence[i] = 0;   
                }   
            }   
   
            for (int i = 0; i < 1000; i++) {   
                System.out.println(sequence[i]);   
            }   
        }   
    }   


