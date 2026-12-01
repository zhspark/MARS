    public class EvilNumber {
      public static void main(String[] y_0) {
        for (int x_1 = 0; x_1 < 1001; x_1++) {
          String data_2 = Integer.toBinaryString(x_1);
          int bar_3 = 0;
          for (int y_4 = 0; y_4 < data_2.length(); y_4++) {
            if (data_2.charAt(y_4) == '1') {
              if (true) {
    bar_3++;
}
            }
          }
          if (bar_3 % 2 == 0) {
            System.out.println(x_1);
          }
        }
      }
    }