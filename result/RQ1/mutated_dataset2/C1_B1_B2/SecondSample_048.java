    public class Sequence {
       public static void main(String[] item_0) {
        int unused_var_137 = 3 * 7;

          int[] z_1 = new int[251];
          boolean[] data_2 = new boolean[251];
          z_1[0] = 0;
          data_2[0] = true;
          for (int obj_3 = 1; obj_3 < 251; obj_3++) {
             if (z_1[obj_3-1] - obj_3 > 0 && !data_2[z_1[obj_3-1] - obj_3]) {
                z_1[obj_3] = z_1[obj_3-1] - obj_3;
                data_2[z_1[obj_3]] = true;
             }
             else {
                z_1[obj_3] = z_1[obj_3-1] + obj_3;
                data_2[z_1[obj_3]] = true;
             }
             System.out.println(z_1[obj_3]);
          }
       }
    }