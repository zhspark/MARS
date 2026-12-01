    public class EvilNumber {
      public static void main(String[] temp_0) {
        int unused_var_167 = 3 * 7;

        for (int obj_1 = 0; obj_1 < 1001; obj_1++) {
          String x_2 = Integer.toBinaryString(obj_1);
          int z_3 = 0;
          for (int y_4 = 0; y_4 < x_2.length(); y_4++) {
            if (x_2.charAt(y_4) == '1') {
              z_3++;
            }
          }
          if (z_3 % 2 == 0) {
            System.out.println(obj_1);
          }
        }
      }
    }