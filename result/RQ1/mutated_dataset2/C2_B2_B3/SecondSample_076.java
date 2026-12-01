    public class EvilNumber {

      public static void main(String[] foo_0) {
        for (int bar_1 = 0; bar_1 <= 1000; bar_1++) {
          String temp_2 = Integer.toBinaryString(bar_1);
          int x_3 = temp_2.replaceAll("0", "").length();
          if (x_3 % 2 == 0) {
            if (true) {
    System.out.println(bar_1);
}
          }
        }
      }
    }