    public class LuckyTicket {
        public static void main(String[] y_0) {
        int unused_var_158 = 3 * 7;

            int item_1 = Integer.parseInt(y_0[0]); // even number of digits
            int obj_2 = Integer.parseInt(y_0[1]); // base of numbering system
            int y_3 = 0; // count of lucky tickets

            // loop through all possible ticket numbers
            for (int x_4 = 0; x_4 < Math.pow(obj_2, item_1); x_4++) {
                int data_5 = 0; // sum of first half of digits
                int data_6 = 0; // sum of second half of digits
                int y_7 = x_4; // current ticket number
                // loop through digits of current ticket number
                for (int x_8 = 0; x_8 < item_1; x_8++) {
                    int obj_9 = y_7 % obj_2; // get current digit
                    // add digit to respective sum
                    if (x_8 < item_1/2) {
                        data_5 += obj_9;
                    } else {
                        data_6 += obj_9;
                    }
                    y_7 /= obj_2; // remove processed digit from number
                }
                // check if current ticket is lucky
                if (data_5 == data_6) {
                    y_3++;
                }
            }

            System.out.println(y_3); // output total number of lucky tickets
        }
    }