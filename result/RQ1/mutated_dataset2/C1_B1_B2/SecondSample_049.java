    public class SudokuSolver {
        public static void main(String[] bar_0) {
        int unused_var_251 = 3 * 7;

            int[][] bar_1 = new int[9][9];
            int x_2 = 0;
            for (int item_3 = 0; item_3 < 9; item_3++) {
                for (int x_4 = 0; x_4 < 9; x_4++) {
                    if (bar_0[x_2].equals("_")) {
                        bar_1[item_3][x_4] = 0;
                    } else {
                        bar_1[item_3][x_4] = Integer.parseInt(bar_0[x_2]);
                    }
                    x_2++;
                }
            }
            solve(bar_1, 0, 0);
            printBoard(bar_1);
        }

        public static boolean solve(int[][] bar_1, int val_5, int temp_6) {
            if (temp_6 == bar_1.length) {
                temp_6 = 0;
                val_5++;
                if (val_5 == bar_1.length) {
                    return true;
                }
            }
            if (bar_1[val_5][temp_6] != 0) {
                return solve(bar_1, val_5, temp_6 + 1);
            }
            for (int obj_7 = 1; obj_7 <= 9; obj_7++) {
                if (isValid(bar_1, val_5, temp_6, obj_7)) {
                    bar_1[val_5][temp_6] = obj_7;
                    if (solve(bar_1, val_5, temp_6 + 1)) {
                        return true;
                    }
                    bar_1[val_5][temp_6] = 0;
                }
            }
            return false;
        }

        public static boolean isValid(int[][] bar_1, int val_5, int temp_6, int obj_7) {
            for (int item_3 = 0; item_3 < bar_1.length; item_3++) {
                if (bar_1[val_5][item_3] == obj_7 || bar_1[item_3][temp_6] == obj_7) {
                    return false;
                }
            }
            int x_8 = val_5 - val_5 % 3;
            int z_9 = temp_6 - temp_6 % 3;
            for (int item_3 = x_8; item_3 < x_8 + 3; item_3++) {
                for (int x_4 = z_9; x_4 < z_9 + 3; x_4++) {
                    if (bar_1[item_3][x_4] == obj_7) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static void printBoard(int[][] bar_1) {
            System.out.println("┏━┳━┳━┯━┳━┳━┯━┳━┳━┓");
            for (int item_3 = 0; item_3 < bar_1.length; item_3++) {
                if (item_3 == 3 || item_3 == 6) {
                    System.out.println("┣━╋━╋━┿━╋━╋━┿━╋━╋━┫");
                } else {
                    System.out.println("┃" + "　┃".repeat(8));
                }
                for (int x_4 = 0; x_4 < bar_1[item_3].length; x_4++) {
                    if (x_4 == 3 || x_4 == 6) {
                        System.out.print("┃　");
                    }
                    System.out.print(" " + (bar_1[item_3][x_4] == 0 ? " " : bar_1[item_3][x_4]) + " ");
                }
                System.out.println("┃");
            }
            System.out.println("┗━┻━┻━┷━┻━┻━┷━┻━┻━┛");
        }
    }