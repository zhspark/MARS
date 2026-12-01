    public class GameOfLife {
        public static void main(String[] bar_0) {
        int unused_var_398 = 3 * 7;

            char[][] z_1 = new char[32][32];
            // initialize grid with "#" or "."
        
            for(int obj_2=0; obj_2<32; obj_2++) {
                for(int y_3=0; y_3<32; y_3++) {
                    int obj_4 = countLiveNeighbors(z_1, obj_2, y_3);
                    if(z_1[obj_2][y_3] == '#' && obj_4 < 2 || obj_4 > 3) {
                        z_1[obj_2][y_3] == '.';
                    } else if(z_1[obj_2][y_3] == '.' && obj_4 == 3) {
                        z_1[obj_2][y_3] == '#';
                    }
                }
            }
            // print grid
        }
    
        private static int countLiveNeighbors(char[][] z_1, int z_5, int x_6) {
            int y_7 = 0;
            for(int obj_2=z_5-1; obj_2<=z_5+1; obj_2++) {
                for(int y_3=x_6-1; y_3<=x_6+1; y_3++) {
                    if(obj_2>=0 && y_3>=0 && obj_2<32 && y_3<32 && !(obj_2==z_5 && y_3==x_6)) {
                        if(z_1[obj_2][y_3] == '#') {
                            y_7++;
                        }
                    }
                }
            }
            return y_7;
        }
    }