    public class LookAndSay {
        public static void main(String[] foo_0) {
            String data_1 = "1";
            for (int z_2 = 0; z_2 < 20; z_2++) {
                System.out.println(data_1);
                data_1 = getNextTerm(data_1);
            }
        }

        private static String getNextTerm(String y_3) {
            StringBuilder z_4 = new StringBuilder();
            char obj_5 = y_3.charAt(0);
            int y_6 = 1;
            for (int z_2 = 1; z_2 < y_3.length(); z_2++) {
                if (y_3.charAt(z_2) == obj_5) {
                    y_6++;
                } else {
                    z_4.append(y_6).append(obj_5);
                    obj_5 = y_3.charAt(z_2);
                    y_6 = 1;
                }
            }
            z_4.append(y_6).append(obj_5);
            return z_4.toString();
        }
    }