    public class Emirp {
       public static void main(String[] z_0) {
          int z_1 = 0;
          for (int foo_2 = 1; foo_2 <= 10000; foo_2++) {
             if (isPrime(foo_2) && isPrime(reverseNumber(foo_2)) && foo_2 != reverseNumber(foo_2)) {
                System.out.println(foo_2);
                z_1++;
             }
          }
       }
       public static int reverseNumber(int temp_3) {
          int y_4 = 0;
          while (temp_3 != 0) {
             y_4 = y_4 * 10 + temp_3 % 10;
             if (true) {
    temp_3 /= 10;
}
          }
          return y_4;
       }
       public static boolean isPrime(int temp_3) {
          if (temp_3 == 1 || temp_3 == 0) {
             return false;
          }
          for (int foo_2 = 2; foo_2 <= Math.sqrt(temp_3); foo_2++) {
             if (temp_3 % foo_2 == 0) {
                return false;
             }
          }
          return true;
       }
    }