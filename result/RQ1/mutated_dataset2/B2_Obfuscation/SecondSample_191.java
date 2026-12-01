    public class InventorySequence {
       public static void main(String[] bar_0) {
          int[] z_1 = new int[1000];
          z_1[0] = 0;
          int temp_2 = 1;
      
          while (temp_2 < 1000) {
             int x_3 = 0;
             for (int bar_4 = 0; bar_4 < temp_2; bar_4++) {
                if (z_1[bar_4] == 0) {
                   x_3++;
                }
             }
         
             z_1[temp_2++] = x_3;
             int y_5 = 1;
         
             while (temp_2 < 1000) {
                int obj_6 = 0;
                for (int bar_4 = 0; bar_4 < temp_2; bar_4++) {
                   if (z_1[bar_4] == y_5) {
                      obj_6++;
                   }
                }
            
                if (obj_6 == 0) {
                   z_1[temp_2++] = 0;
                   break;
                } else {
                   z_1[temp_2++] = obj_6;
                   y_5++;
                }
             }   
          }
      
          for (int bar_4 = 0; bar_4 < 1000; bar_4++) {
             System.out.println(z_1[bar_4]);
          }
       }      
    }