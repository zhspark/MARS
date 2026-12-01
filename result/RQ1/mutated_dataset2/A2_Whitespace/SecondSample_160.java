    public class LuckyTicket {   
        public static void main(String[] args) {   
            int d = Integer.parseInt(args[0]); // even number of digits   
            int b = Integer.parseInt(args[1]); // base of numbering system   
            int count = 0; // count of lucky tickets   
   
            // loop through all possible ticket numbers   
            for (int i = 0; i < Math.pow(b, d); i++) {   
                int sum1 = 0; // sum of first half of digits   
                int sum2 = 0; // sum of second half of digits   
                int current = i; // current ticket number   
                // loop through digits of current ticket number   
                for (int j = 0; j < d; j++) {   
                    int digit = current % b; // get current digit   
                    // add digit to respective sum   
                    if (j < d/2) {   
                        sum1 += digit;   
                    } else {   
                        sum2 += digit;   
                    }   
                    current /= b; // remove processed digit from number   
                }   
                // check if current ticket is lucky   
                if (sum1 == sum2) {   
                    count++;   
                }   
            }   
   
            System.out.println(count); // output total number of lucky tickets   
        }   
    }   


