    public class HappyNumbers {

      public static void main(String[] y_0) {
        int unused_var_422 = 3 * 7;

        for (int temp_1 = 1; temp_1 <= 1000; temp_1++) {
          if (isHappy(temp_1)) {
            System.out.println(temp_1);
          }
        }
      }

      public static boolean isHappy(int data_2) {
        int z_3 = 0;
        while (data_2 != 1 && data_2 != 4) {
          while (data_2 > 0) {
            int foo_4 = data_2 % 10;
            z_3 += foo_4 * foo_4;
            data_2 /= 10;
          }
          data_2 = z_3;
          z_3 = 0;
        }
        return data_2 == 1;
      }
    }