    public class GameOfLife {
        public static void main(String[] y_0) {
            char[][] y_1 = new char[32][32];
            // initialize grid with "#" or "."
        
            for(int bar_2=0; bar_2<32; bar_2++) {
                for(int item_3=0; item_3<32; item_3++) {
                    int item_4 = countLiveNeighbors(y_1, bar_2, item_3);
                    if(y_1[bar_2][item_3] == '#' && item_4 < 2 || item_4 > 3) {
                        y_1[bar_2][item_3] == '.';
                    } else if(y_1[bar_2][item_3] == '.' && item_4 == 3) {
                        y_1[bar_2][item_3] == '#';
                    }
                }
            }
            // print grid
        }
    
        private static int countLiveNeighbors(char[][] y_1, int foo_5, int obj_6) {
            int item_7 = 0;
            for(int bar_2=foo_5-1; bar_2<=foo_5+1; bar_2++) {
                for(int item_3=obj_6-1; item_3<=obj_6+1; item_3++) {
                    if(bar_2>=0 && item_3>=0 && bar_2<32 && item_3<32 && !(bar_2==foo_5 && item_3==obj_6)) {
                        if(y_1[bar_2][item_3] == '#') {
                            item_7++;
                        }
                    }
                }
            }
            return item_7;
        }
    }