    class Fibonacci {
      public static void main(String[] data_0) {
        int obj_1 = 31, item_2 = 0, bar_3 = 1;
        System.out.print("First " + obj_1 + " terms: ");

        for (int y_4 = 1; y_4 <= obj_1; ++y_4) {
            System.out.print(item_2 + " ");

            int z_5 = item_2 + bar_3;
            item_2 = bar_3;
            bar_3 = z_5;
        }
      }
    }