    public class ChristmasTrees {
        public static void main(String[] z_0) {
            for (int foo_1 = 3; foo_1 <= 9; foo_1++) {
                drawTree(foo_1);
                System.out.println(); // blank line separator
            }
        }

        private static void drawTree(int foo_1) {
            int item_2 = foo_1 / 3;
            int z_3 = 1;
            for (int y_4 = 0; y_4 < foo_1; y_4++) {
                drawRow(foo_1, item_2, z_3, y_4);
                z_3 += (y_4 < foo_1 - 1) ? 2 : 0; // increase branch width except for last row
            }
            drawTrunk(foo_1, item_2);
        }

        private static void drawRow(int foo_1, int item_2, int z_3, int y_4) {
            int obj_5 = foo_1 - y_4 - 1;
            for (int y_6 = 0; y_6 < obj_5; y_6++) {
                System.out.print(" ");
            }
            for (int y_6 = 0; y_6 < z_3; y_6++) {
                System.out.print("*");
            }
            System.out.println();
        }

        private static void drawTrunk(int foo_1, int item_2) {
            int obj_5 = foo_1 - 1;
            for (int y_6 = 0; y_6 < obj_5; y_6++) {
                System.out.print(" ");
            }
            System.out.println("*"); // single asterisk for trunk base
            for (int y_6 = 0; y_6 < item_2 - 1; y_6++) { // additional lines for trunk height
                for (int x_7 = 0; x_7 < obj_5; x_7++) {
                    System.out.print(" ");
                }
                System.out.println("*");
            }
        }
    }