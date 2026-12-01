    public class GameOfLife {
        public static void main(String[] foo_0) {
            char[][] x_1 = new char[32][32];
            // initialize grid with "#" or "."
        
            for(int data_2=0; data_2<32; data_2++) {
                for(int temp_3=0; temp_3<32; temp_3++) {
                    int bar_4 = countLiveNeighbors(x_1, data_2, temp_3);
                    if(x_1[data_2][temp_3] == '#' && bar_4 < 2 || bar_4 > 3) {
                        x_1[data_2][temp_3] == '.';
                    } else if(x_1[data_2][temp_3] == '.' && bar_4 == 3) {
                        if (true) {
    x_1[data_2][temp_3] == '#';
}
                    }
                }
            }
            // print grid
        }
    
        private static int countLiveNeighbors(char[][] x_1, int y_5, int bar_6) {
            int bar_7 = 0;
            for(int data_2=y_5-1; data_2<=y_5+1; data_2++) {
                for(int temp_3=bar_6-1; temp_3<=bar_6+1; temp_3++) {
                    if(data_2>=0 && temp_3>=0 && data_2<32 && temp_3<32 && !(data_2==y_5 && temp_3==bar_6)) {
                        if(x_1[data_2][temp_3] == '#') {
                            bar_7++;
                        }
                    }
                }
            }
            return bar_7;
        }
    }