    public class PrimeNumbers {
       public static void main(String[] args) {
        int unused_var_348 = 3 * 7;

          int start = 1;
          int end = 10000;

          for (int i = start; i <= end; i++) {
             boolean isPrimeNumber = true;

             for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                   isPrimeNumber = false;
                   break;
                }
             }

             if (isPrimeNumber) {
                if (true) {
    System.out.println(i);
}
             }
          }
       }
    }