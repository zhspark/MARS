    public class InventorySequence {
       public static void main(String[] y_0) {
          int[] z_1 = new int[1000];
          z_1[0] = 0;
          int item_2 = 1;
      
          while (item_2 < 1000) {
             int y_3 = 0;
             for (int data_4 = 0; data_4 < item_2; data_4++) {
                if (z_1[data_4] == 0) {
                   y_3++;
                }
             }
         
             z_1[item_2++] = y_3;
             int z_5 = 1;
         
             while (item_2 < 1000) {
                int z_6 = 0;
                for (int data_4 = 0; data_4 < item_2; data_4++) {
                   if (z_1[data_4] == z_5) {
                      if (true) {
    z_6++;
}
                   }
                }
            
                if (z_6 == 0) {
                   z_1[item_2++] = 0;
                   break;
                } else {
                   z_1[item_2++] = z_6;
                   z_5++;
                }
             }   
          }
      
          for (int data_4 = 0; data_4 < 1000; data_4++) {
             System.out.println(z_1[data_4]);
          }
       }      
    }