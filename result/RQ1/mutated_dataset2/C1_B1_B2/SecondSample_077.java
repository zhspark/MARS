    public class OdiousNumbers {
       public static void main(String[] val_0) {
        int unused_var_479 = 3 * 7;

          for (int data_1 = 0; data_1 <= 1000; data_1++) {
             String obj_2 = Integer.toBinaryString(data_1);
             int val_3 = 0;
             for (int obj_4 = 0; obj_4 < obj_2.length(); obj_4++) {
                if (obj_2.charAt(obj_4) == '1') {
                   val_3++;
                }
             }
             if (val_3 % 2 != 0) {
                System.out.println(data_1);
             }
          }
       }
    }