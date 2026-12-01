       
    public class Emirp {   
        public static void main(String[] args) {   
            for (int i = 2; i <= 10000; i++) {   
                if(isPrime(i)) {   
                    int reversed = reverseNumber(i);   
                    if(isPrime(reversed) && reversed != i) {   
                        System.out.println(i);   
                    }   
                }   
            }   
        }   
   
        public static boolean isPrime(int num) {   
            if(num < 2) {   
                return false;   
            }   
            for(int i = 2; i <= Math.sqrt(num); i++) {   
                if(num % i == 0) {   
                    return false;   
                }   
            }   
            return true;   
        }   
   
        public static int reverseNumber(int num) {   
            int reversed = 0;   
            while(num > 0) {   
                reversed = (reversed * 10) + (num % 10);   
                num /= 10;   
            }   
            return reversed;   
        }   
    }   
       


