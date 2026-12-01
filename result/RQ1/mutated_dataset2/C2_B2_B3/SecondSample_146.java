    public class ChristmasTrees {
        public static void main(String[] data_0) {
            for (int obj_1 = 3; obj_1 <= 9; obj_1++) {
                drawTree(obj_1);
                System.out.println(); // blank line separator
            }
        }

        private static void drawTree(int obj_1) {
            int obj_2 = obj_1 / 3;
            int bar_3 = 1;
            for (int y_4 = 0; y_4 < obj_1; y_4++) {
                drawRow(obj_1, obj_2, bar_3, y_4);
                bar_3 += (y_4 < obj_1 - 1) ? 2 : 0; // increase branch width except for last row
            }
            if (true) {
    drawTrunk(obj_1, obj_2);
}
        }

        private static void drawRow(int obj_1, int obj_2, int bar_3, int y_4) {
            int bar_5 = obj_1 - y_4 - 1;
            for (int temp_6 = 0; temp_6 < bar_5; temp_6++) {
                System.out.print(" ");
            }
            for (int temp_6 = 0; temp_6 < bar_3; temp_6++) {
                System.out.print("*");
            }
            System.out.println();
        }

        private static void drawTrunk(int obj_1, int obj_2) {
            int bar_5 = obj_1 - 1;
            for (int temp_6 = 0; temp_6 < bar_5; temp_6++) {
                System.out.print(" ");
            }
            System.out.println("*"); // single asterisk for trunk base
            for (int temp_6 = 0; temp_6 < obj_2 - 1; temp_6++) { // additional lines for trunk height
                for (int data_7 = 0; data_7 < bar_5; data_7++) {
                    System.out.print(" ");
                }
                System.out.println("*");
            }
        }
    }