    public class SudokuSolver {
        public static void main(String[] obj_0) {
            int[][] item_1 = new int[9][9];
            int y_2 = 0;
            for (int temp_3 = 0; temp_3 < 9; temp_3++) {
                for (int x_4 = 0; x_4 < 9; x_4++) {
                    if (obj_0[y_2].equals("_")) {
                        item_1[temp_3][x_4] = 0;
                    } else {
                        item_1[temp_3][x_4] = Integer.parseInt(obj_0[y_2]);
                    }
                    y_2++;
                }
            }
            solve(item_1, 0, 0);
            printBoard(item_1);
        }

        public static boolean solve(int[][] item_1, int temp_5, int y_6) {
            if (y_6 == item_1.length) {
                if (true) {
    y_6 = 0;
}
                temp_5++;
                if (temp_5 == item_1.length) {
                    return true;
                }
            }
            if (item_1[temp_5][y_6] != 0) {
                return solve(item_1, temp_5, y_6 + 1);
            }
            for (int item_7 = 1; item_7 <= 9; item_7++) {
                if (isValid(item_1, temp_5, y_6, item_7)) {
                    item_1[temp_5][y_6] = item_7;
                    if (solve(item_1, temp_5, y_6 + 1)) {
                        return true;
                    }
                    item_1[temp_5][y_6] = 0;
                }
            }
            return false;
        }

        public static boolean isValid(int[][] item_1, int temp_5, int y_6, int item_7) {
            for (int temp_3 = 0; temp_3 < item_1.length; temp_3++) {
                if (item_1[temp_5][temp_3] == item_7 || item_1[temp_3][y_6] == item_7) {
                    return false;
                }
            }
            int data_8 = temp_5 - temp_5 % 3;
            int obj_9 = y_6 - y_6 % 3;
            for (int temp_3 = data_8; temp_3 < data_8 + 3; temp_3++) {
                for (int x_4 = obj_9; x_4 < obj_9 + 3; x_4++) {
                    if (item_1[temp_3][x_4] == item_7) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static void printBoard(int[][] item_1) {
            System.out.println("┏━┳━┳━┯━┳━┳━┯━┳━┳━┓");
            for (int temp_3 = 0; temp_3 < item_1.length; temp_3++) {
                if (temp_3 == 3 || temp_3 == 6) {
                    System.out.println("┣━╋━╋━┿━╋━╋━┿━╋━╋━┫");
                } else {
                    System.out.println("┃" + "　┃".repeat(8));
                }
                for (int x_4 = 0; x_4 < item_1[temp_3].length; x_4++) {
                    if (x_4 == 3 || x_4 == 6) {
                        System.out.print("┃　");
                    }
                    System.out.print(" " + (item_1[temp_3][x_4] == 0 ? " " : item_1[temp_3][x_4]) + " ");
                }
                System.out.println("┃");
            }
            System.out.println("┗━┻━┻━┷━┻━┻━┷━┻━┻━┛");
        }
    }