    public class SudokuSolver {
        public static void main(String[] temp_0) {
            int[][] item_1 = new int[9][9];
            int x_2 = 0;
            for (int val_3 = 0; val_3 < 9; val_3++) {
                for (int data_4 = 0; data_4 < 9; data_4++) {
                    if (temp_0[x_2].equals("_")) {
                        item_1[val_3][data_4] = 0;
                    } else {
                        item_1[val_3][data_4] = Integer.parseInt(temp_0[x_2]);
                    }
                    x_2++;
                }
            }
            solve(item_1, 0, 0);
            printBoard(item_1);
        }

        public static boolean solve(int[][] item_1, int y_5, int y_6) {
            if (y_6 == item_1.length) {
                y_6 = 0;
                y_5++;
                if (y_5 == item_1.length) {
                    return true;
                }
            }
            if (item_1[y_5][y_6] != 0) {
                return solve(item_1, y_5, y_6 + 1);
            }
            for (int x_7 = 1; x_7 <= 9; x_7++) {
                if (isValid(item_1, y_5, y_6, x_7)) {
                    item_1[y_5][y_6] = x_7;
                    if (solve(item_1, y_5, y_6 + 1)) {
                        return true;
                    }
                    item_1[y_5][y_6] = 0;
                }
            }
            return false;
        }

        public static boolean isValid(int[][] item_1, int y_5, int y_6, int x_7) {
            for (int val_3 = 0; val_3 < item_1.length; val_3++) {
                if (item_1[y_5][val_3] == x_7 || item_1[val_3][y_6] == x_7) {
                    return false;
                }
            }
            int foo_8 = y_5 - y_5 % 3;
            int z_9 = y_6 - y_6 % 3;
            for (int val_3 = foo_8; val_3 < foo_8 + 3; val_3++) {
                for (int data_4 = z_9; data_4 < z_9 + 3; data_4++) {
                    if (item_1[val_3][data_4] == x_7) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static void printBoard(int[][] item_1) {
            System.out.println("┏━┳━┳━┯━┳━┳━┯━┳━┳━┓");
            for (int val_3 = 0; val_3 < item_1.length; val_3++) {
                if (val_3 == 3 || val_3 == 6) {
                    System.out.println("┣━╋━╋━┿━╋━╋━┿━╋━╋━┫");
                } else {
                    System.out.println("┃" + "　┃".repeat(8));
                }
                for (int data_4 = 0; data_4 < item_1[val_3].length; data_4++) {
                    if (data_4 == 3 || data_4 == 6) {
                        System.out.print("┃　");
                    }
                    System.out.print(" " + (item_1[val_3][data_4] == 0 ? " " : item_1[val_3][data_4]) + " ");
                }
                System.out.println("┃");
            }
            System.out.println("┗━┻━┻━┷━┻━┻━┷━┻━┻━┛");
        }
    }