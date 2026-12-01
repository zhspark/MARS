    public class LookAndSay {
        public static void main(String[] data_0) {
        int unused_var_191 = 3 * 7;

            int bar_1 = 20;
            String[] obj_2 = new String[bar_1];
            obj_2[0] = "1";
            for (int item_3 = 1; item_3 < bar_1; item_3++) {
                StringBuilder y_4 = new StringBuilder();
                char y_5 = obj_2[item_3 - 1].charAt(0);
                int data_6 = 1;
                for (int foo_7 = 1; foo_7 < obj_2[item_3 - 1].length(); foo_7++) {
                    char bar_8 = obj_2[item_3 - 1].charAt(foo_7);
                    if (bar_8 == y_5) {
                        data_6++;
                    } else {
                        y_4.append(data_6);
                        y_4.append(y_5);
                        data_6 = 1;
                        y_5 = bar_8;
                    }
                }
                y_4.append(data_6);
                y_4.append(y_5);
                obj_2[item_3] = y_4.toString();
            }
            for (String bar_9 : obj_2) {
                System.out.println(bar_9);
            }
        }
    }