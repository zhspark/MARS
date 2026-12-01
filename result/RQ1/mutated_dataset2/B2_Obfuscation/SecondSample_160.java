    public class LuckyTicket {
        public static void main(String[] foo_0) {
            int obj_1 = Integer.parseInt(foo_0[0]); // even number of digits
            int item_2 = Integer.parseInt(foo_0[1]); // base of numbering system
            int bar_3 = 0; // count of lucky tickets

            // loop through all possible ticket numbers
            for (int data_4 = 0; data_4 < Math.pow(item_2, obj_1); data_4++) {
                int obj_5 = 0; // sum of first half of digits
                int obj_6 = 0; // sum of second half of digits
                int temp_7 = data_4; // current ticket number
                // loop through digits of current ticket number
                for (int obj_8 = 0; obj_8 < obj_1; obj_8++) {
                    int y_9 = temp_7 % item_2; // get current digit
                    // add digit to respective sum
                    if (obj_8 < obj_1/2) {
                        obj_5 += y_9;
                    } else {
                        obj_6 += y_9;
                    }
                    temp_7 /= item_2; // remove processed digit from number
                }
                // check if current ticket is lucky
                if (obj_5 == obj_6) {
                    bar_3++;
                }
            }

            System.out.println(bar_3); // output total number of lucky tickets
        }
    }