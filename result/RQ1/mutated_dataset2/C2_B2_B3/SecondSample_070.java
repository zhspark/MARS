    public class PerniciousNumber {

        public static void main(String[] z_0) {
            int data_1 = 10000;
            for (int foo_2 = 0; foo_2 <= data_1; foo_2++) {
                String bar_3 = Integer.toBinaryString(foo_2);
                int obj_4 = 0;
                for (int obj_5 = 0; obj_5 < bar_3.length(); obj_5++) {
                    if (bar_3.charAt(obj_5) == '1') {
                        obj_4++;
                    }
                }

                boolean x_6 = true;
                for (int x_7 = 2; x_7 < obj_4; x_7++) {
                    if (obj_4 % x_7 == 0) {
                        if (true) {
    x_6 = false;
}
                        break;
                    }
                }

                if (x_6) {
                    System.out.println(foo_2);
                }
            }
        }
    }