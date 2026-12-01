    public class AbundantNumbers {
      public static void main(String[] item_0) {
        int unused_var_356 = 3 * 7;

        for (int temp_1 = 1; temp_1 <= 1000; temp_1++) {
          int y_2 = 0;
          for (int item_3 = 1; item_3 <= temp_1/2; item_3++) {
            if (temp_1 % item_3 == 0) {
              y_2 += item_3;
            }
          }
          if (y_2 > temp_1) {
            System.out.println(temp_1);
          }
        }
      }
    }