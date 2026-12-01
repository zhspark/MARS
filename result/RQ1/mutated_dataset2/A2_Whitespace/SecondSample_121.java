    public class CatalanNumbers {   
        public static void main(String[] args) {   
            for (int n = 0; n <= 99; n++) {   
                long result = binomial(2*n, n)/(n+1);   
                System.out.println(result);   
            }   
        }   
   
        private static long binomial(int n, int k) {   
            if (k > n-k) {   
                k = n-k;   
            }   
            long b = 1;   
            for (int i = 1, m = n; i <= k; i++, m--) {   
                b = b*m/i;   
            }   
            return b;   
        }   
    }   


