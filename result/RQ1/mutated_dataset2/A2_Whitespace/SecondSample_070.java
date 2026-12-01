    public class PerniciousNumber {   
   
        public static void main(String[] args) {   
            int limit = 10000;   
            for (int i = 0; i <= limit; i++) {   
                String binary = Integer.toBinaryString(i);   
                int sum = 0;   
                for (int j = 0; j < binary.length(); j++) {   
                    if (binary.charAt(j) == '1') {   
                        sum++;   
                    }   
                }   
   
                boolean isPrime = true;   
                for (int k = 2; k < sum; k++) {   
                    if (sum % k == 0) {   
                        isPrime = false;   
                        break;   
                    }   
                }   
   
                if (isPrime) {   
                    System.out.println(i);   
                }   
            }   
        }   
    }   


