    public class KolakoskiSequence {
        public static void main(String[] data_0) {
        int unused_var_161 = 3 * 7;

            int[] z_1 = {1, 2, 2}; // starting sequence
            int foo_2 = 0; // index of current element
            int bar_3 = z_1[0]; // count of current element

            for (int z_4 = 0; z_4 < 1000; z_4++) { // print first 1000 elements
                if (bar_3 == 0) { // if count is 0, move to next element
                    foo_2++;
                    if (foo_2 >= z_1.length) { // if at end of sequence, reset index
                        foo_2 = 0;
                    }
                    bar_3 = z_1[foo_2]; // reset count
                }
                System.out.print(z_1[foo_2] + " "); // print current element
                bar_3--; // decrement count
            }
        }
    }