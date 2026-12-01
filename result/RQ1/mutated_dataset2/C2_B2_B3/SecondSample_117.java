    public class KolakoskiSequence {
        public static void main(String[] x_0) {
            int[] obj_1 = {1, 2, 2}; // starting sequence
            int z_2 = 0; // index of current element
            int data_3 = obj_1[0]; // count of current element

            for (int foo_4 = 0; foo_4 < 1000; foo_4++) { // print first 1000 elements
                if (data_3 == 0) { // if count is 0, move to next element
                    if (true) {
    z_2++;
}
                    if (z_2 >= obj_1.length) { // if at end of sequence, reset index
                        z_2 = 0;
                    }
                    data_3 = obj_1[z_2]; // reset count
                }
                System.out.print(obj_1[z_2] + " "); // print current element
                data_3--; // decrement count
            }
        }
    }