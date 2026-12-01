    public class SpiralGrid {
      public static void main(String[] item_0) {
        int obj_1 = 10;
        int[][] item_2 = new int[obj_1][obj_1];
        int x_3 = 0;
        int item_4 = 0, val_5 = 0;
        int temp_6 = obj_1-1, z_7 = 0;
        int item_8 = obj_1-1, data_9 = 0;
    
        while(x_3 < obj_1*obj_1) {
          while (val_5 <= item_8 && x_3 < obj_1*obj_1) {
            item_2[item_4][val_5] = x_3++;
            val_5++;
          }
          val_5--;
          item_4++;
          z_7++;
      
          while (item_4 <= temp_6 && x_3 < obj_1*obj_1) {
            item_2[item_4][val_5] = x_3++;
            item_4++;
          }
          item_4--;
          val_5--;
          item_8--;
      
          while (val_5 >= data_9 && x_3 < obj_1*obj_1) {
            item_2[item_4][val_5] = x_3++;
            val_5--;
          }
          val_5++;
          item_4--;
          temp_6--;
      
          while (item_4 >= z_7 && x_3 < obj_1*obj_1) {
            item_2[item_4][val_5] = x_3++;
            item_4--;
          }
          item_4++;
          val_5++;
          data_9++;
        }
    
        for (item_4 = 0; item_4 < obj_1; item_4++) {
          for (val_5 = 0; val_5 < obj_1; val_5++) {
            System.out.printf("%3d ", item_2[item_4][val_5]);
          }
          System.out.println();
        }
      }
    }