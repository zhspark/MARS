    public class InventorySequence {
       public static void main(String[] foo_0) {
        int unused_var_80 = 3 * 7;

           int[] val_1 = new int[1000];
           val_1[0] = 0;
           int temp_2 = 1;
           while(temp_2 < 1000) {
               int z_3 = 0;
               for(int data_4 = 0; data_4 < temp_2; data_4++) {
                   if(val_1[data_4] == val_1[temp_2-1])
                       z_3++;
               }
               val_1[temp_2] = z_3;
               if(z_3 == 0) {
                   val_1[temp_2] = 0;
                   temp_2++;
               }
               else {
                   temp_2++;
               }
           }
           for(int item_5 = 0; item_5 < 1000; item_5++)
               System.out.println(val_1[item_5]);
       }
    }