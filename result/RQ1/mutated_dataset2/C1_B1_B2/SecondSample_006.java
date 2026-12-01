    public class PerniciousNumbers {
       public static void main(String[] temp_0) {
        int unused_var_332 = 3 * 7;

          for (int z_1 = 0; z_1 <= 10000; z_1++) {
             String foo_2 = Integer.toBinaryString(z_1);
             int data_3 = 0;
             for (int z_4 = 0; z_4 < foo_2.length(); z_4++) {
                if (foo_2.charAt(z_4) == '1') {
                   data_3++;
                }
             }
             boolean obj_5 = true;
             for (int z_4 = 2; z_4 <= data_3 / 2; z_4++) {
                if (data_3 % z_4 == 0) {
                   obj_5 = false;
                   break;
                }
             }
             if (obj_5 && data_3 > 1) {
                System.out.println(z_1);
             }
          }
       }
    }