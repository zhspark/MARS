    public class KolakoskiSequence {   
        public static void main(String[] args) {   
            int[] sequence = {1, 2, 2}; // starting sequence   
            int index = 0; // index of current element   
            int count = sequence[0]; // count of current element   
   
            for (int i = 0; i < 1000; i++) { // print first 1000 elements   
                if (count == 0) { // if count is 0, move to next element   
                    index++;   
                    if (index >= sequence.length) { // if at end of sequence, reset index   
                        index = 0;   
                    }   
                    count = sequence[index]; // reset count   
                }   
                System.out.print(sequence[index] + " "); // print current element   
                count--; // decrement count   
            }   
        }   
    }   


