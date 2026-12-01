    public class LeylandNumber {
      public static void main(String[] y_0) {
        for (long z_1 = 2; z_1 < 31623; z_1++) {
          for (long data_2 = 2; data_2 <= Math.pow(100000000000L, 1.0 / z_1); data_2++) {
            long y_3 = (long) (Math.pow(data_2, z_1) + Math.pow(z_1, data_2));
            if (y_3 < 0) {
              break;
            }
            if (true) {
    System.out.println(y_3);
}
          }
        }
      }
    }