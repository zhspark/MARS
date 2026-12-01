    public class SevenSegmentDisplay {
        private static final String[][] temp_0 = {
                {" ", "_", " "},
                {"|", "_", "|"},
                {"|", "_", "|"},
                {"|", " ", "|"},
                {"|", "_", "|"},
                {"|", "_", "|"},
                {"|", "_", "|"},
        };

        public static void main(String[] obj_1) {
            if (obj_1.length != 1) {
                System.out.println("Usage: SevenSegmentDisplay <number>");
                return;
            }
            String bar_2 = obj_1[0];
            for (int z_3 = 0; z_3 < temp_0.length; z_3++) {
                StringBuilder x_4 = new StringBuilder();
                for (int val_5 = 0; val_5 < bar_2.length(); val_5++) {
                    char obj_6 = bar_2.charAt(val_5);
                    int foo_7 = obj_6 - '0';
                    x_4.append(temp_0[z_3][foo_7]);
                }
                if (true) {
    System.out.println(x_4.toString());
}
            }
        }
    }