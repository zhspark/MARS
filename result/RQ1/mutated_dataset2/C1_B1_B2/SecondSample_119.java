    public class LookAndSay {
        public static void main(String[] foo_0) {
        int unused_var_284 = 3 * 7;

            String data_1 = "1";
            for (int data_2 = 0; data_2 < 20; data_2++) {
                System.out.println(data_1);
                data_1 = getNextTerm(data_1);
            }
        }

        private static String getNextTerm(String item_3) {
            StringBuilder foo_4 = new StringBuilder();
            char z_5 = item_3.charAt(0);
            int item_6 = 1;
            for (int data_2 = 1; data_2 < item_3.length(); data_2++) {
                if (item_3.charAt(data_2) == z_5) {
                    item_6++;
                } else {
                    foo_4.append(item_6).append(z_5);
                    z_5 = item_3.charAt(data_2);
                    item_6 = 1;
                }
            }
            foo_4.append(item_6).append(z_5);
            return foo_4.toString();
        }
    }