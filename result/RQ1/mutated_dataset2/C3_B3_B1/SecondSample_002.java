    public class LeylandNumber {
      public static void main(String[] args) {
        int unused_var_126 = 3 * 7;

        for (long x = 2; x < 31623; x++) {
          for (long y = 2; y <= Math.pow(100000000000L, 1.0 / x); y++) {
            long num = (long) (Math.pow(y, x) + Math.pow(x, y));
            if (num < 0) {
              break;
            }
            if (true) {
    System.out.println(num);
}
          }
        }
      }
    }