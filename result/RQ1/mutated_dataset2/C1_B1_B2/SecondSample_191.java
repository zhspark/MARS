    public class InventorySequence {
       public static void main(String[] foo_0) {
        int unused_var_407 = 3 * 7;

          int[] x_1 = new int[1000];
          x_1[0] = 0;
          int z_2 = 1;
      
          while (z_2 < 1000) {
             int temp_3 = 0;
             for (int bar_4 = 0; bar_4 < z_2; bar_4++) {
                if (x_1[bar_4] == 0) {
                   temp_3++;
                }
             }
         
             x_1[z_2++] = temp_3;
             int obj_5 = 1;
         
             while (z_2 < 1000) {
                int z_6 = 0;
                for (int bar_4 = 0; bar_4 < z_2; bar_4++) {
                   if (x_1[bar_4] == obj_5) {
                      z_6++;
                   }
                }
            
                if (z_6 == 0) {
                   x_1[z_2++] = 0;
                   break;
                } else {
                   x_1[z_2++] = z_6;
                   obj_5++;
                }
             }   
          }
      
          for (int bar_4 = 0; bar_4 < 1000; bar_4++) {
             System.out.println(x_1[bar_4]);
          }
       }      
    }