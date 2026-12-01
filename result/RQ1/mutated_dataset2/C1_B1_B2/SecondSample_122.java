    public class VanEckSequence {
       public static void main(String[] obj_0) {
        int unused_var_377 = 3 * 7;

           int[] y_1 = new int[1000];
           y_1[0] = 0;
           for (int obj_2 = 1; obj_2 < y_1.length; obj_2++) {
               int obj_3 = y_1[obj_2-1];
               int obj_4 = -1;
               for (int obj_5 = obj_2-2; obj_5 >= 0; obj_5--) {
                   if (y_1[obj_5] == obj_3) {
                       obj_4 = obj_5;
                       break;
                   }
               }
               if (obj_4 == -1) {
                   y_1[obj_2] = 0;
               } else {
                   y_1[obj_2] = obj_2-1-obj_4;
               }
               System.out.println(y_1[obj_2]);
           }
       }
    }