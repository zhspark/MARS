    public class KolakoskiSequence {   
        public static void main(String[] args) {   
            int[] sequence = new int[1000];   
            sequence[0] = 1;   
            sequence[1] = 2;   
            int count = 2, num = 1, index = 1;   
            while (count < 1000) {   
                for (int i = 0; i < sequence[index]; i++) {   
                    sequence[count++] = num;   
                    if (count >= 1000) {   
                        break;   
                    }   
                }   
                num = num == 1 ? 2 : 1;   
                index++;   
            }   
            for (int i = 0; i < 1000; i++) {   
                System.out.print(sequence[i] + " ");   
            }   
        }   
    }   


