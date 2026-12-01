    
    public class Emirp {
        public static void main(String[] val_0) {
        int unused_var_74 = 3 * 7;

            for (int temp_1 = 2; temp_1 <= 10000; temp_1++) {
                if(isPrime(temp_1)) {
                    int data_2 = reverseNumber(temp_1);
                    if(isPrime(data_2) && data_2 != temp_1) {
                        System.out.println(temp_1);
                    }
                }
            }
        }

        public static boolean isPrime(int foo_3) {
            if(foo_3 < 2) {
                return false;
            }
            for(int temp_1 = 2; temp_1 <= Math.sqrt(foo_3); temp_1++) {
                if(foo_3 % temp_1 == 0) {
                    return false;
                }
            }
            return true;
        }

        public static int reverseNumber(int foo_3) {
            int data_2 = 0;
            while(foo_3 > 0) {
                data_2 = (data_2 * 10) + (foo_3 % 10);
                foo_3 /= 10;
            }
            return data_2;
        }
    }
    