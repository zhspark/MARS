    public class InventorySequence {
       public static void main(String[] bar_0) {
           int[] data_1 = new int[1000];
           data_1[0] = 0;
           int obj_2 = 1;
           while(obj_2 < 1000) {
               int x_3 = 0;
               for(int obj_4 = 0; obj_4 < obj_2; obj_4++) {
                   if(data_1[obj_4] == data_1[obj_2-1])
                       x_3++;
               }
               data_1[obj_2] = x_3;
               if(x_3 == 0) {
                   if (true) {
    data_1[obj_2] = 0;
}
                   obj_2++;
               }
               else {
                   obj_2++;
               }
           }
           for(int foo_5 = 0; foo_5 < 1000; foo_5++)
               System.out.println(data_1[foo_5]);
       }
    }