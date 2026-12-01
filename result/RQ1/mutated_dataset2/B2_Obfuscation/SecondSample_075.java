    
    public class Emirp {
        public static void main(String[] val_0) {
            for (int temp_1 = 2; temp_1 <= 10000; temp_1++) {
                if(isPrime(temp_1)) {
                    int val_2 = reverseNumber(temp_1);
                    if(isPrime(val_2) && val_2 != temp_1) {
                        System.out.println(temp_1);
                    }
                }
            }
        }

        public static boolean isPrime(int data_3) {
            if(data_3 < 2) {
                return false;
            }
            for(int temp_1 = 2; temp_1 <= Math.sqrt(data_3); temp_1++) {
                if(data_3 % temp_1 == 0) {
                    return false;
                }
            }
            return true;
        }

        public static int reverseNumber(int data_3) {
            int val_2 = 0;
            while(data_3 > 0) {
                val_2 = (val_2 * 10) + (data_3 % 10);
                data_3 /= 10;
            }
            return val_2;
        }
    }
    