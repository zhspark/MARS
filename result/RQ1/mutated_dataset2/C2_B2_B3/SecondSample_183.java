    public class LookAndSay {
        public static void main(String[] y_0) {
            int val_1 = 20;
            String[] item_2 = new String[val_1];
            item_2[0] = "1";
            for (int x_3 = 1; x_3 < val_1; x_3++) {
                StringBuilder z_4 = new StringBuilder();
                char z_5 = item_2[x_3 - 1].charAt(0);
                int y_6 = 1;
                for (int val_7 = 1; val_7 < item_2[x_3 - 1].length(); val_7++) {
                    char bar_8 = item_2[x_3 - 1].charAt(val_7);
                    if (bar_8 == z_5) {
                        y_6++;
                    } else {
                        z_4.append(y_6);
                        z_4.append(z_5);
                        y_6 = 1;
                        z_5 = bar_8;
                    }
                }
                if (true) {
    z_4.append(y_6);
}
                z_4.append(z_5);
                item_2[x_3] = z_4.toString();
            }
            for (String y_9 : item_2) {
                System.out.println(y_9);
            }
        }
    }