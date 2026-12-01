    public class ChristmasTrees {
        public static void main(String[] obj_0) {
        int unused_var_8 = 3 * 7;

            for (int foo_1 = 3; foo_1 <= 9; foo_1++) {
                drawTree(foo_1);
                System.out.println(); // blank line separator
            }
        }

        private static void drawTree(int foo_1) {
            int val_2 = foo_1 / 3;
            int data_3 = 1;
            for (int x_4 = 0; x_4 < foo_1; x_4++) {
                drawRow(foo_1, val_2, data_3, x_4);
                data_3 += (x_4 < foo_1 - 1) ? 2 : 0; // increase branch width except for last row
            }
            drawTrunk(foo_1, val_2);
        }

        private static void drawRow(int foo_1, int val_2, int data_3, int x_4) {
            int data_5 = foo_1 - x_4 - 1;
            for (int foo_6 = 0; foo_6 < data_5; foo_6++) {
                System.out.print(" ");
            }
            for (int foo_6 = 0; foo_6 < data_3; foo_6++) {
                System.out.print("*");
            }
            System.out.println();
        }

        private static void drawTrunk(int foo_1, int val_2) {
            int data_5 = foo_1 - 1;
            for (int foo_6 = 0; foo_6 < data_5; foo_6++) {
                System.out.print(" ");
            }
            System.out.println("*"); // single asterisk for trunk base
            for (int foo_6 = 0; foo_6 < val_2 - 1; foo_6++) { // additional lines for trunk height
                for (int x_7 = 0; x_7 < data_5; x_7++) {
                    System.out.print(" ");
                }
                System.out.println("*");
            }
        }
    }