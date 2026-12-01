    public class SmithNumber {   
        public static void main(String[] args) {   
            for (int i = 1; i <= 10000; i++) {   
                if (isSmithNumber(i)) {   
                    System.out.println(i);   
                }   
            }   
        }   
   
        private static boolean isSmithNumber(int number) {   
            int digitSum = digitSum(number);   
            int factorSum = factorSum(number);   
            return digitSum == factorSum && !isPrime(number);   
        }   
   
        private static int digitSum(int number) {   
            int sum = 0;   
            while (number > 0) {   
                sum += number % 10;   
                number /= 10;   
            }   
            return sum;   
        }   
   
        private static int factorSum(int number) {   
            int sum = 0;   
            for (int i = 2; i <= number; i++) {   
                while (number % i == 0) {   
                    sum += digitSum(i);   
                    number /= i;   
                }   
            }   
            return sum;   
        }   
   
        private static boolean isPrime(int number) {   
            if (number < 2) {   
                return false;   
            }   
            for (int i = 2; i <= Math.sqrt(number); i++) {   
                if (number % i == 0) {   
                    return false;   
                }   
            }   
            return true;   
        }   
    }   


