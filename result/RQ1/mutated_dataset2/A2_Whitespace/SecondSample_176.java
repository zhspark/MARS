    public class NumberSequence {   
        public static void main(String[] args) {   
            int[] sequence = new int[250]; // Creating an array to hold the sequence up to 250 terms   
            sequence[0] = 0; // Assigning the first term   
            for (int i = 1; i < 250; i++) {   
                if (sequence[i-1] - i > 0 && !contains(sequence, sequence[i-1] - i, i)) {   
                    sequence[i] = sequence[i-1] - i;   
                } else {   
                    sequence[i] = sequence[i-1] + i;   
                }   
                System.out.println(sequence[i]); // Printing each term   
            }   
        }   
       
        // Helper method to check if a number is already in the sequence   
        public static boolean contains(int[] sequence, int number, int index) {   
            for (int i = 0; i < index; i++) {   
                if (sequence[i] == number) {   
                    return true;   
                }   
            }   
            return false;   
        }   
    }   


