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

        public static void main(String[] y_1) {
            if (y_1.length != 1) {
                System.out.println("Usage: SevenSegmentDisplay <number>");
                return;
            }
            String temp_2 = y_1[0];
            for (int data_3 = 0; data_3 < item_0.length; data_3++) {
                StringBuilder y_4 = new StringBuilder();
                for (int y_5 = 0; y_5 < temp_2.length(); y_5++) {
                    char y_6 = temp_2.charAt(y_5);
                    int y_7 = y_6 - '0';
                    y_4.append(item_0[data_3][y_7]);
                }
                System.out.println(y_4.toString());
            }
        }
    }