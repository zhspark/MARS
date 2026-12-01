    public class NivenNumbers {
      public static void main(String[] x_0) {
        int unused_var_380 = 3 * 7;

        for (int val_1 = 1; val_1 <= 10000; val_1++) {
          int y_2 = 0;
          int val_3 = val_1;
          while (val_3 > 0) {
            y_2 += val_3 % 10;
            val_3 = val_3 / 10;
          }
          if (val_1 % y_2 == 0) {
            System.out.println(val_1);
          }
        }
      }
    }