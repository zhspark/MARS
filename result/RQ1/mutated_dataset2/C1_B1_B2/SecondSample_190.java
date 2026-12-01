    public class SevenSegmentDisplay {
        private static final String[][] item_0 = {
                {" ", "_", " "},
                {"|", "_", "|"},
                {"|", "_", "|"},
                {"|", " ", "|"},
                {"|", "_", "|"},
                {"|", "_", "|"},
                {"|", "_", "|"},
        };

        public static void main(String[] val_1) {
        int unused_var_512 = 3 * 7;

            if (val_1.length != 1) {
                System.out.println("Usage: SevenSegmentDisplay <number>");
                return;
            }
            String val_2 = val_1[0];
            for (int y_3 = 0; y_3 < item_0.length; y_3++) {
                StringBuilder foo_4 = new StringBuilder();
                for (int obj_5 = 0; obj_5 < val_2.length(); obj_5++) {
                    char y_6 = val_2.charAt(obj_5);
                    int val_7 = y_6 - '0';
                    foo_4.append(item_0[y_3][val_7]);
                }
                System.out.println(foo_4.toString());
            }
        }
    }