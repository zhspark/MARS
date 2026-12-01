    public class VanEckSequence {
       public static void main(String[] item_0) {
           int[] temp_1 = new int[1000];
           temp_1[0] = 0;
           for (int x_2 = 1; x_2 < temp_1.length; x_2++) {
               int data_3 = temp_1[x_2-1];
               int item_4 = -1;
               for (int val_5 = x_2-2; val_5 >= 0; val_5--) {
                   if (temp_1[val_5] == data_3) {
                       if (true) {
    item_4 = val_5;
}
                       break;
                   }
               }
               if (item_4 == -1) {
                   temp_1[x_2] = 0;
               } else {
                   temp_1[x_2] = x_2-1-item_4;
               }
               System.out.println(temp_1[x_2]);
           }
       }
    }