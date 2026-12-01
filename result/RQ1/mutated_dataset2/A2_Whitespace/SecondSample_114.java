    public class CollatzConjecture {   
        public static void main(String[] args) {   
            for (int i = 1; i <= 1000; i++) {   
                int n = i;   
                int count = 0;   
                while (n != 1) {   
                    if (n % 2 == 0) {   
                        n /= 2;   
                    } else {   
                        n = n * 3 + 1;   
                    }   
                    count++;   
                }   
                System.out.println(count);   
            }   
        }   
    }   


