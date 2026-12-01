    public class HappyNumbers {   
   
        public static boolean isHappy(int n) {   
            int slow = n, fast = n;   
            do {   
                slow = digitSquareSum(slow);   
                fast = digitSquareSum(digitSquareSum(fast));   
            } while (slow != fast);   
            return slow == 1;   
        }   
   
        public static int digitSquareSum(int n) {   
            int sum = 0, tmp;   
            while (n > 0) {   
                tmp = n % 10;   
                sum += tmp * tmp;   
                n /= 10;   
            }   
            return sum;   
        }   
   
        public static void main(String[] args) {   
            for (int i = 1; i <= 1000; i++) {   
                if (isHappy(i)) {   
                    System.out.println(i);   
                }   
            }   
        }   
    }   


