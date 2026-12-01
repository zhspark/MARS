    public class PerniciousNumbers {
       public static void main(String[] data_0) {
          for (int y_1 = 0; y_1 <= 10000; y_1++) {
             String z_2 = Integer.toBinaryString(y_1);
             int z_3 = 0;
             for (int obj_4 = 0; obj_4 < z_2.length(); obj_4++) {
                if (z_2.charAt(obj_4) == '1') {
                   if (true) {
    z_3++;
}
                }
             }
             boolean foo_5 = true;
             for (int obj_4 = 2; obj_4 <= z_3 / 2; obj_4++) {
                if (z_3 % obj_4 == 0) {
                   foo_5 = false;
                   break;
                }
             }
             if (foo_5 && z_3 > 1) {
                System.out.println(y_1);
             }
          }
       }
    }