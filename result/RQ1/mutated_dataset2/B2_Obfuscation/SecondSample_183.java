    public class LookAndSay {
        public static void main(String[] bar_0) {
            int bar_1 = 20;
            String[] item_2 = new String[bar_1];
            item_2[0] = "1";
            for (int y_3 = 1; y_3 < bar_1; y_3++) {
                StringBuilder val_4 = new StringBuilder();
                char bar_5 = item_2[y_3 - 1].charAt(0);
                int data_6 = 1;
                for (int x_7 = 1; x_7 < item_2[y_3 - 1].length(); x_7++) {
                    char z_8 = item_2[y_3 - 1].charAt(x_7);
                    if (z_8 == bar_5) {
                        data_6++;
                    } else {
                        val_4.append(data_6);
                        val_4.append(bar_5);
                        data_6 = 1;
                        bar_5 = z_8;
                    }
                }
                val_4.append(data_6);
                val_4.append(bar_5);
                item_2[y_3] = val_4.toString();
            }
            for (String z_9 : item_2) {
                System.out.println(z_9);
            }
        }
    }