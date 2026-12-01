    public class ChristmasTrees {   
        public static void main(String[] args) {   
            for (int size = 3; size <= 9; size++) {   
                drawTree(size);   
                System.out.println(); // blank line separator   
            }   
        }   
   
        private static void drawTree(int size) {   
            int trunkHeight = size / 3;   
            int branchWidth = 1;   
            for (int row = 0; row < size; row++) {   
                drawRow(size, trunkHeight, branchWidth, row);   
                branchWidth += (row < size - 1) ? 2 : 0; // increase branch width except for last row   
            }   
            drawTrunk(size, trunkHeight);   
        }   
   
        private static void drawRow(int size, int trunkHeight, int branchWidth, int row) {   
            int spaces = size - row - 1;   
            for (int i = 0; i < spaces; i++) {   
                System.out.print(" ");   
            }   
            for (int i = 0; i < branchWidth; i++) {   
                System.out.print("*");   
            }   
            System.out.println();   
        }   
   
        private static void drawTrunk(int size, int trunkHeight) {   
            int spaces = size - 1;   
            for (int i = 0; i < spaces; i++) {   
                System.out.print(" ");   
            }   
            System.out.println("*"); // single asterisk for trunk base   
            for (int i = 0; i < trunkHeight - 1; i++) { // additional lines for trunk height   
                for (int j = 0; j < spaces; j++) {   
                    System.out.print(" ");   
                }   
                System.out.println("*");   
            }   
        }   
    }   


