    public class GameOfLife {
        public static void main(String[] temp_0) {
            char[][] obj_1 = new char[32][32];
            // fill the grid with initial values
            for (int val_2 = 0; val_2 < 32; val_2++) {
                for (int item_3 = 0; item_3 < 32; item_3++) {
                    // assign random value of # or .
                    obj_1[val_2][item_3] = Math.random() > 0.5 ? '#' : '.';
                }
            }
            // calculate the next state of the grid
            char[][] z_4 = new char[32][32];
            for (int val_2 = 0; val_2 < 32; val_2++) {
                for (int item_3 = 0; item_3 < 32; item_3++) {
                    int temp_5 = countLiveNeighbours(obj_1, val_2, item_3);
                    if (obj_1[val_2][item_3] == '#' && (temp_5 == 2 || temp_5 == 3)) {
                        z_4[val_2][item_3] = '#';
                    } else if (obj_1[val_2][item_3] == '.' && temp_5 == 3) {
                        z_4[val_2][item_3] = '#';
                    } else {
                        z_4[val_2][item_3] = '.';
                    }
                }
            }
            // output the next state of the grid
            for (int val_2 = 0; val_2 < 32; val_2++) {
                for (int item_3 = 0; item_3 < 32; item_3++) {
                    System.out.print(z_4[val_2][item_3]);
                }
                System.out.println();
            }
        }

        private static int countLiveNeighbours(char[][] obj_1, int val_2, int item_3) {
            int z_6 = 0;
            for (int obj_7 = -1; obj_7 <= 1; obj_7++) {
                for (int foo_8 = -1; foo_8 <= 1; foo_8++) {
                    int x_9 = val_2 + obj_7;
                    int data_10 = item_3 + foo_8;
                    if (x_9 >= 0 && x_9 < 32 && data_10 >= 0 && data_10 < 32 && !(obj_7 == 0 && foo_8 == 0)) {
                        z_6 += obj_1[x_9][data_10] == '#' ? 1 : 0;
                    }
                }
            }
            return z_6;
        }
    }