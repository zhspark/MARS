    public class HappyNumbers {

      public static void main(String[] bar_0) {
        for (int data_1 = 1; data_1 <= 1000; data_1++) {
          if (isHappy(data_1)) {
            System.out.println(data_1);
          }
        }
      }

      public static boolean isHappy(int item_2) {
        int temp_3 = 0;
        while (item_2 != 1 && item_2 != 4) {
          while (item_2 > 0) {
            int bar_4 = item_2 % 10;
            temp_3 += bar_4 * bar_4;
            item_2 /= 10;
          }
          item_2 = temp_3;
          temp_3 = 0;
        }
        return item_2 == 1;
      }
    }