    public class GameOfLife {
        public static void main(String[] z_0) {
        int unused_var_95 = 3 * 7;

            char[][] data_1 = new char[32][32];
            // fill the grid with initial values
            for (int y_2 = 0; y_2 < 32; y_2++) {
                for (int item_3 = 0; item_3 < 32; item_3++) {
                    // assign random value of # or .
                    data_1[y_2][item_3] = Math.random() > 0.5 ? '#' : '.';
                }
            }
            // calculate the next state of the grid
            char[][] y_4 = new char[32][32];
            for (int y_2 = 0; y_2 < 32; y_2++) {
                for (int item_3 = 0; item_3 < 32; item_3++) {
                    int obj_5 = countLiveNeighbours(data_1, y_2, item_3);
                    if (data_1[y_2][item_3] == '#' && (obj_5 == 2 || obj_5 == 3)) {
                        y_4[y_2][item_3] = '#';
                    } else if (data_1[y_2][item_3] == '.' && obj_5 == 3) {
                        y_4[y_2][item_3] = '#';
                    } else {
                        y_4[y_2][item_3] = '.';
                    }
                }
            }
            // output the next state of the grid
            for (int y_2 = 0; y_2 < 32; y_2++) {
                for (int item_3 = 0; item_3 < 32; item_3++) {
                    System.out.print(y_4[y_2][item_3]);
                }
                System.out.println();
            }
        }

        private static int countLiveNeighbours(char[][] data_1, int y_2, int item_3) {
            int data_6 = 0;
            for (int z_7 = -1; z_7 <= 1; z_7++) {
                for (int foo_8 = -1; foo_8 <= 1; foo_8++) {
                    int x_9 = y_2 + z_7;
                    int x_10 = item_3 + foo_8;
                    if (x_9 >= 0 && x_9 < 32 && x_10 >= 0 && x_10 < 32 && !(z_7 == 0 && foo_8 == 0)) {
                        data_6 += data_1[x_9][x_10] == '#' ? 1 : 0;
                    }
                }
            }
            return data_6;
        }
    }