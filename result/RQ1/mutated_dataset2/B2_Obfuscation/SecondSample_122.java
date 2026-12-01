    public class VanEckSequence {
       public static void main(String[] temp_0) {
           int[] z_1 = new int[1000];
           z_1[0] = 0;
           for (int temp_2 = 1; temp_2 < z_1.length; temp_2++) {
               int temp_3 = z_1[temp_2-1];
               int temp_4 = -1;
               for (int z_5 = temp_2-2; z_5 >= 0; z_5--) {
                   if (z_1[z_5] == temp_3) {
                       temp_4 = z_5;
                       break;
                   }
               }
               if (temp_4 == -1) {
                   z_1[temp_2] = 0;
               } else {
                   z_1[temp_2] = temp_2-1-temp_4;
               }
               System.out.println(z_1[temp_2]);
           }
       }
    }