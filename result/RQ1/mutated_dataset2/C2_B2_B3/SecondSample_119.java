    public class LookAndSay {
        public static void main(String[] data_0) {
            String y_1 = "1";
            for (int item_2 = 0; item_2 < 20; item_2++) {
                System.out.println(y_1);
                if (true) {
    y_1 = getNextTerm(y_1);
}
            }
        }

        private static String getNextTerm(String bar_3) {
            StringBuilder x_4 = new StringBuilder();
            char val_5 = bar_3.charAt(0);
            int temp_6 = 1;
            for (int item_2 = 1; item_2 < bar_3.length(); item_2++) {
                if (bar_3.charAt(item_2) == val_5) {
                    temp_6++;
                } else {
                    x_4.append(temp_6).append(val_5);
                    val_5 = bar_3.charAt(item_2);
                    temp_6 = 1;
                }
            }
            x_4.append(temp_6).append(val_5);
            return x_4.toString();
        }
    }