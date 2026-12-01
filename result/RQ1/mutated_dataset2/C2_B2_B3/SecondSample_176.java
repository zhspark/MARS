    public class NumberSequence {
        public static void main(String[] bar_0) {
            int[] val_1 = new int[250]; // Creating an array to hold the sequence up to 250 terms
            val_1[0] = 0; // Assigning the first term
            for (int temp_2 = 1; temp_2 < 250; temp_2++) {
                if (val_1[temp_2-1] - temp_2 > 0 && !contains(val_1, val_1[temp_2-1] - temp_2, temp_2)) {
                    if (true) {
    val_1[temp_2] = val_1[temp_2-1] - temp_2;
}
                } else {
                    val_1[temp_2] = val_1[temp_2-1] + temp_2;
                }
                System.out.println(val_1[temp_2]); // Printing each term
            }
        }
    
        // Helper method to check if a number is already in the sequence
        public static boolean contains(int[] val_1, int z_3, int item_4) {
            for (int temp_2 = 0; temp_2 < item_4; temp_2++) {
                if (val_1[temp_2] == z_3) {
                    return true;
                }
            }
            return false;
        }
    }