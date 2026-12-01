       
    public class LeylandNumbers {   
        public static void main(String[] args) {   
            long max = 100000000000L;   
            for (long x = 2; x * x < max; x++) {   
                for (long y = 2; y <= Math.pow(max, 1.0 / (x - 1)); y++) {   
                    long n = (long) (Math.pow(x, y) + Math.pow(y, x));   
                    if (n >= max) {   
                        break;   
                    }   
                    System.out.println(n);   
                }   
            }   
        }   
    }   
       


