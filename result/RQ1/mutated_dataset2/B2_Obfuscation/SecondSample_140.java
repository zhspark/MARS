    public class EvilNumber {
      public static void main(String[] foo_0) {
        for (int x_1 = 0; x_1 < 1001; x_1++) {
          String z_2 = Integer.toBinaryString(x_1);
          int temp_3 = 0;
          for (int bar_4 = 0; bar_4 < z_2.length(); bar_4++) {
            if (z_2.charAt(bar_4) == '1') {
              temp_3++;
            }
          }
          if (temp_3 % 2 == 0) {
            System.out.println(x_1);
          }
        }
      }
    }