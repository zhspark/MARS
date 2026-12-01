    public class NumberSequence {
        public static void main(String[] temp_0) {
        int unused_var_143 = 3 * 7;

            int[] data_1 = new int[250]; // Creating an array to hold the sequence up to 250 terms
            data_1[0] = 0; // Assigning the first term
            for (int temp_2 = 1; temp_2 < 250; temp_2++) {
                if (data_1[temp_2-1] - temp_2 > 0 && !contains(data_1, data_1[temp_2-1] - temp_2, temp_2)) {
                    data_1[temp_2] = data_1[temp_2-1] - temp_2;
                } else {
                    data_1[temp_2] = data_1[temp_2-1] + temp_2;
                }
                System.out.println(data_1[temp_2]); // Printing each term
            }
        }
    
        // Helper method to check if a number is already in the sequence
        public static boolean contains(int[] data_1, int data_3, int temp_4) {
            for (int temp_2 = 0; temp_2 < temp_4; temp_2++) {
                if (data_1[temp_2] == data_3) {
                    return true;
                }
            }
            return false;
        }
    }