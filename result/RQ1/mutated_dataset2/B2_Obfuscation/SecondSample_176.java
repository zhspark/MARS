    public class NumberSequence {
        public static void main(String[] z_0) {
            int[] obj_1 = new int[250]; // Creating an array to hold the sequence up to 250 terms
            obj_1[0] = 0; // Assigning the first term
            for (int temp_2 = 1; temp_2 < 250; temp_2++) {
                if (obj_1[temp_2-1] - temp_2 > 0 && !contains(obj_1, obj_1[temp_2-1] - temp_2, temp_2)) {
                    obj_1[temp_2] = obj_1[temp_2-1] - temp_2;
                } else {
                    obj_1[temp_2] = obj_1[temp_2-1] + temp_2;
                }
                System.out.println(obj_1[temp_2]); // Printing each term
            }
        }
    
        // Helper method to check if a number is already in the sequence
        public static boolean contains(int[] obj_1, int foo_3, int z_4) {
            for (int temp_2 = 0; temp_2 < z_4; temp_2++) {
                if (obj_1[temp_2] == foo_3) {
                    return true;
                }
            }
            return false;
        }
    }