    public class KolakoskiSequence {   
        public static void main(String[] args) {   
            int[] sequence = new int[1000];   
            sequence[0] = 1;   
            sequence[1] = 2;   
            int index = 2;   
            int runLength = 1;   
            int currentNumber = 2;   
            while (index < 1000) {   
                for (int i = 0; i < runLength; i++) {   
                    sequence[index++] = currentNumber;   
                }   
                currentNumber = currentNumber == 1 ? 2 : 1;   
                runLength = sequence[runLength] == 1 ? 2 : 1;   
            }   
            for (int i = 0; i < sequence.length; i++) {   
                System.out.print(sequence[i] + " ");   
            }   
        }   
    }   


