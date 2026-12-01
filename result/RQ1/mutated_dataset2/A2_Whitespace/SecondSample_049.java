    public class SudokuSolver {   
        public static void main(String[] args) {   
            int[][] board = new int[9][9];   
            int index = 0;   
            for (int i = 0; i < 9; i++) {   
                for (int j = 0; j < 9; j++) {   
                    if (args[index].equals("_")) {   
                        board[i][j] = 0;   
                    } else {   
                        board[i][j] = Integer.parseInt(args[index]);   
                    }   
                    index++;   
                }   
            }   
            solve(board, 0, 0);   
            printBoard(board);   
        }   
   
        public static boolean solve(int[][] board, int row, int col) {   
            if (col == board.length) {   
                col = 0;   
                row++;   
                if (row == board.length) {   
                    return true;   
                }   
            }   
            if (board[row][col] != 0) {   
                return solve(board, row, col + 1);   
            }   
            for (int num = 1; num <= 9; num++) {   
                if (isValid(board, row, col, num)) {   
                    board[row][col] = num;   
                    if (solve(board, row, col + 1)) {   
                        return true;   
                    }   
                    board[row][col] = 0;   
                }   
            }   
            return false;   
        }   
   
        public static boolean isValid(int[][] board, int row, int col, int num) {   
            for (int i = 0; i < board.length; i++) {   
                if (board[row][i] == num || board[i][col] == num) {   
                    return false;   
                }   
            }   
            int subRow = row - row % 3;   
            int subCol = col - col % 3;   
            for (int i = subRow; i < subRow + 3; i++) {   
                for (int j = subCol; j < subCol + 3; j++) {   
                    if (board[i][j] == num) {   
                        return false;   
                    }   
                }   
            }   
            return true;   
        }   
   
        public static void printBoard(int[][] board) {   
            System.out.println("┏━┳━┳━┯━┳━┳━┯━┳━┳━┓");   
            for (int i = 0; i < board.length; i++) {   
                if (i == 3 || i == 6) {   
                    System.out.println("┣━╋━╋━┿━╋━╋━┿━╋━╋━┫");   
                } else {   
                    System.out.println("┃" + "　┃".repeat(8));   
                }   
                for (int j = 0; j < board[i].length; j++) {   
                    if (j == 3 || j == 6) {   
                        System.out.print("┃　");   
                    }   
                    System.out.print(" " + (board[i][j] == 0 ? " " : board[i][j]) + " ");   
                }   
                System.out.println("┃");   
            }   
            System.out.println("┗━┻━┻━┷━┻━┻━┷━┻━┻━┛");   
        }   
    }   


