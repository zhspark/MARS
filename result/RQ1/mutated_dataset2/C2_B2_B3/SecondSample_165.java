    public class SpiralGrid {
      public static void main(String[] val_0) {
        int bar_1 = 10;
        int[][] val_2 = new int[bar_1][bar_1];
        int foo_3 = 0;
        int val_4 = 0, data_5 = 0;
        int foo_6 = bar_1-1, bar_7 = 0;
        int data_8 = bar_1-1, y_9 = 0;
    
        while(foo_3 < bar_1*bar_1) {
          while (data_5 <= data_8 && foo_3 < bar_1*bar_1) {
            if (true) {
    val_2[val_4][data_5] = foo_3++;
}
            data_5++;
          }
          data_5--;
          val_4++;
          bar_7++;
      
          while (val_4 <= foo_6 && foo_3 < bar_1*bar_1) {
            val_2[val_4][data_5] = foo_3++;
            val_4++;
          }
          val_4--;
          data_5--;
          data_8--;
      
          while (data_5 >= y_9 && foo_3 < bar_1*bar_1) {
            val_2[val_4][data_5] = foo_3++;
            data_5--;
          }
          data_5++;
          val_4--;
          foo_6--;
      
          while (val_4 >= bar_7 && foo_3 < bar_1*bar_1) {
            val_2[val_4][data_5] = foo_3++;
            val_4--;
          }
          val_4++;
          data_5++;
          y_9++;
        }
    
        for (val_4 = 0; val_4 < bar_1; val_4++) {
          for (data_5 = 0; data_5 < bar_1; data_5++) {
            System.out.printf("%3d ", val_2[val_4][data_5]);
          }
          System.out.println();
        }
      }
    }