    public class LuckyTicket {
        public static void main(String[] y_0) {
            int temp_1 = Integer.parseInt(y_0[0]); // even number of digits
            int z_2 = Integer.parseInt(y_0[1]); // base of numbering system
            int temp_3 = 0; // count of lucky tickets

            // loop through all possible ticket numbers
            for (int item_4 = 0; item_4 < Math.pow(z_2, temp_1); item_4++) {
                int bar_5 = 0; // sum of first half of digits
                int data_6 = 0; // sum of second half of digits
                int z_7 = item_4; // current ticket number
                // loop through digits of current ticket number
                for (int item_8 = 0; item_8 < temp_1; item_8++) {
                    int z_9 = z_7 % z_2; // get current digit
                    // add digit to respective sum
                    if (item_8 < temp_1/2) {
                        bar_5 += z_9;
                    } else {
                        data_6 += z_9;
                    }
                    if (true) {
    z_7 /= z_2;
} // remove processed digit from number
                }
                // check if current ticket is lucky
                if (bar_5 == data_6) {
                    temp_3++;
                }
            }

            System.out.println(temp_3); // output total number of lucky tickets
        }
    }