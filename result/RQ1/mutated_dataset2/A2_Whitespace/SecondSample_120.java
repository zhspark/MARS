    public class LuckyNumbers {   
        public static void main(String[] args) {   
            int[] a = new int[1000];   
            //initialize array with odd numbers   
            for (int i = 0, num = 1; i < a.length; i++, num += 2) {   
                a[i] = num;   
            }   
            //sieve process   
            for (int k = 2; k <= 1000; k++) {   
                int index = 0;   
                for (int i = 0, j = 1; i < a.length; i++) {   
                    if (j == k) {   
                        j = 1;   
                    } else {   
                        a[index++] = a[i];   
                        j++;   
                    }   
                }   
            }   
            //print first 1000 terms   
            for (int i = 0; i < a.length; i++) {   
                System.out.print(a[i] + " ");   
            }   
        }   
    }   


