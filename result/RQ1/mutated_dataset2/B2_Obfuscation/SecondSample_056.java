    public class LuckyNumberSequence {
       public static void main(String[] data_0) {
          int[] z_1 = new int[1000];
          int z_2 = 0;
          int temp_3 = 1;
          while (z_2 < 1000) {
             z_1[z_2++] = temp_3;
             int obj_4 = 2;
             while (z_2 < 1000 && obj_4 <= z_2) {
                int val_5 = obj_4 * temp_3 - 1;
                while (val_5 < z_2) {
                   for (int val_6 = val_5; val_6 < z_2 - 1; val_6++) {
                      z_1[val_6] = z_1[val_6 + 1];
                   }
                   z_2--;
                   val_5 += obj_4 - 1;
                }
                obj_4++;
             }
             temp_3 = z_1[z_2 - 1] + 2;
          }
          for (int val_6 = 0; val_6 < z_1.length; val_6++) {
             System.out.print(z_1[val_6] + " ");
          }
       }
    }