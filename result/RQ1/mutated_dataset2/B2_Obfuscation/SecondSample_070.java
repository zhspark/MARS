    public class PerniciousNumber {

        public static void main(String[] y_0) {
            int x_1 = 10000;
            for (int temp_2 = 0; temp_2 <= x_1; temp_2++) {
                String foo_3 = Integer.toBinaryString(temp_2);
                int data_4 = 0;
                for (int z_5 = 0; z_5 < foo_3.length(); z_5++) {
                    if (foo_3.charAt(z_5) == '1') {
                        data_4++;
                    }
                }

                boolean data_6 = true;
                for (int foo_7 = 2; foo_7 < data_4; foo_7++) {
                    if (data_4 % foo_7 == 0) {
                        data_6 = false;
                        break;
                    }
                }

                if (data_6) {
                    System.out.println(temp_2);
                }
            }
        }
    }