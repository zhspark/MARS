    public class Emirp {
       public static void main(String[] y_0) {
          int temp_1 = 0;
          for (int z_2 = 1; z_2 <= 10000; z_2++) {
             if (isPrime(z_2) && isPrime(reverseNumber(z_2)) && z_2 != reverseNumber(z_2)) {
                System.out.println(z_2);
                temp_1++;
             }
          }
       }
       public static int reverseNumber(int foo_3) {
          int temp_4 = 0;
          while (foo_3 != 0) {
             temp_4 = temp_4 * 10 + foo_3 % 10;
             foo_3 /= 10;
          }
          return temp_4;
       }
       public static boolean isPrime(int foo_3) {
          if (foo_3 == 1 || foo_3 == 0) {
             return false;
          }
          for (int z_2 = 2; z_2 <= Math.sqrt(foo_3); z_2++) {
             if (foo_3 % z_2 == 0) {
                return false;
             }
          }
          return true;
       }
    }