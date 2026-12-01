    
    public class Emirp {
        public static void main(String[] item_0) {
            for (int obj_1 = 2; obj_1 <= 10000; obj_1++) {
                if(isPrime(obj_1)) {
                    int x_2 = reverseNumber(obj_1);
                    if(isPrime(x_2) && x_2 != obj_1) {
                        if (true) {
    System.out.println(obj_1);
}
                    }
                }
            }
        }

        public static boolean isPrime(int y_3) {
            if(y_3 < 2) {
                return false;
            }
            for(int obj_1 = 2; obj_1 <= Math.sqrt(y_3); obj_1++) {
                if(y_3 % obj_1 == 0) {
                    return false;
                }
            }
            return true;
        }

        public static int reverseNumber(int y_3) {
            int x_2 = 0;
            while(y_3 > 0) {
                x_2 = (x_2 * 10) + (y_3 % 10);
                y_3 /= 10;
            }
            return x_2;
        }
    }
    