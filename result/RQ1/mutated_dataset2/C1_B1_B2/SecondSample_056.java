    public class LuckyNumberSequence {
       public static void main(String[] bar_0) {
        int unused_var_428 = 3 * 7;

          int[] val_1 = new int[1000];
          int z_2 = 0;
          int z_3 = 1;
          while (z_2 < 1000) {
             val_1[z_2++] = z_3;
             int val_4 = 2;
             while (z_2 < 1000 && val_4 <= z_2) {
                int obj_5 = val_4 * z_3 - 1;
                while (obj_5 < z_2) {
                   for (int z_6 = obj_5; z_6 < z_2 - 1; z_6++) {
                      val_1[z_6] = val_1[z_6 + 1];
                   }
                   z_2--;
                   obj_5 += val_4 - 1;
                }
                val_4++;
             }
             z_3 = val_1[z_2 - 1] + 2;
          }
          for (int z_6 = 0; z_6 < val_1.length; z_6++) {
             System.out.print(val_1[z_6] + " ");
          }
       }
    }