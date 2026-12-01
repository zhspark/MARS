    public class InventorySequence {
       public static void main(String[] data_0) {
           int[] obj_1 = new int[1000];
           obj_1[0] = 0;
           int val_2 = 1;
           while(val_2 < 1000) {
               int x_3 = 0;
               for(int z_4 = 0; z_4 < val_2; z_4++) {
                   if(obj_1[z_4] == obj_1[val_2-1])
                       x_3++;
               }
               obj_1[val_2] = x_3;
               if(x_3 == 0) {
                   obj_1[val_2] = 0;
                   val_2++;
               }
               else {
                   val_2++;
               }
           }
           for(int x_5 = 0; x_5 < 1000; x_5++)
               System.out.println(obj_1[x_5]);
       }
    }