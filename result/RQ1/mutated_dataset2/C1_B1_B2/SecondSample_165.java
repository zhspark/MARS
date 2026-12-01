    public class SpiralGrid {
      public static void main(String[] z_0) {
        int unused_var_482 = 3 * 7;

        int bar_1 = 10;
        int[][] z_2 = new int[bar_1][bar_1];
        int obj_3 = 0;
        int x_4 = 0, data_5 = 0;
        int temp_6 = bar_1-1, y_7 = 0;
        int data_8 = bar_1-1, temp_9 = 0;
    
        while(obj_3 < bar_1*bar_1) {
          while (data_5 <= data_8 && obj_3 < bar_1*bar_1) {
            z_2[x_4][data_5] = obj_3++;
            data_5++;
          }
          data_5--;
          x_4++;
          y_7++;
      
          while (x_4 <= temp_6 && obj_3 < bar_1*bar_1) {
            z_2[x_4][data_5] = obj_3++;
            x_4++;
          }
          x_4--;
          data_5--;
          data_8--;
      
          while (data_5 >= temp_9 && obj_3 < bar_1*bar_1) {
            z_2[x_4][data_5] = obj_3++;
            data_5--;
          }
          data_5++;
          x_4--;
          temp_6--;
      
          while (x_4 >= y_7 && obj_3 < bar_1*bar_1) {
            z_2[x_4][data_5] = obj_3++;
            x_4--;
          }
          x_4++;
          data_5++;
          temp_9++;
        }
    
        for (x_4 = 0; x_4 < bar_1; x_4++) {
          for (data_5 = 0; data_5 < bar_1; data_5++) {
            System.out.printf("%3d ", z_2[x_4][data_5]);
          }
          System.out.println();
        }
      }
    }