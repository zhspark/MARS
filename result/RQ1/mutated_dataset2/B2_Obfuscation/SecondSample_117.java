    public class KolakoskiSequence {
        public static void main(String[] y_0) {
            int[] y_1 = {1, 2, 2}; // starting sequence
            int temp_2 = 0; // index of current element
            int foo_3 = y_1[0]; // count of current element

            for (int foo_4 = 0; foo_4 < 1000; foo_4++) { // print first 1000 elements
                if (foo_3 == 0) { // if count is 0, move to next element
                    temp_2++;
                    if (temp_2 >= y_1.length) { // if at end of sequence, reset index
                        temp_2 = 0;
                    }
                    foo_3 = y_1[temp_2]; // reset count
                }
                System.out.print(y_1[temp_2] + " "); // print current element
                foo_3--; // decrement count
            }
        }
    }