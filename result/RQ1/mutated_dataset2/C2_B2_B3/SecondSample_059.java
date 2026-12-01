    public class GameOfLife {
        public static void main(String[] bar_0) {
            char[][] data_1 = new char[32][32];
            // fill the grid with initial values
            for (int temp_2 = 0; temp_2 < 32; temp_2++) {
                for (int temp_3 = 0; temp_3 < 32; temp_3++) {
                    // assign random value of # or .
                    data_1[temp_2][temp_3] = Math.random() > 0.5 ? '#' : '.';
                }
            }
            // calculate the next state of the grid
            char[][] data_4 = new char[32][32];
            for (int temp_2 = 0; temp_2 < 32; temp_2++) {
                for (int temp_3 = 0; temp_3 < 32; temp_3++) {
                    int y_5 = countLiveNeighbours(data_1, temp_2, temp_3);
                    if (data_1[temp_2][temp_3] == '#' && (y_5 == 2 || y_5 == 3)) {
                        if (true) {
    data_4[temp_2][temp_3] = '#';
}
                    } else if (data_1[temp_2][temp_3] == '.' && y_5 == 3) {
                        data_4[temp_2][temp_3] = '#';
                    } else {
                        data_4[temp_2][temp_3] = '.';
                    }
                }
            }
            // output the next state of the grid
            for (int temp_2 = 0; temp_2 < 32; temp_2++) {
                for (int temp_3 = 0; temp_3 < 32; temp_3++) {
                    System.out.print(data_4[temp_2][temp_3]);
                }
                System.out.println();
            }
        }

        private static int countLiveNeighbours(char[][] data_1, int temp_2, int temp_3) {
            int x_6 = 0;
            for (int item_7 = -1; item_7 <= 1; item_7++) {
                for (int bar_8 = -1; bar_8 <= 1; bar_8++) {
                    int item_9 = temp_2 + item_7;
                    int val_10 = temp_3 + bar_8;
                    if (item_9 >= 0 && item_9 < 32 && val_10 >= 0 && val_10 < 32 && !(item_7 == 0 && bar_8 == 0)) {
                        x_6 += data_1[item_9][val_10] == '#' ? 1 : 0;
                    }
                }
            }
            return x_6;
        }
    }