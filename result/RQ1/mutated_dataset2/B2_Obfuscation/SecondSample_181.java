    public class KolakoskiSequence {
        public static void main(String[] y_0) {
            int[] y_1 = new int[1000];
            y_1[0] = 1;
            y_1[1] = 2;
            int y_2 = 2, z_3 = 1, bar_4 = 1;
            while (y_2 < 1000) {
                for (int bar_5 = 0; bar_5 < y_1[bar_4]; bar_5++) {
                    y_1[y_2++] = z_3;
                    if (y_2 >= 1000) {
                        break;
                    }
                }
                z_3 = z_3 == 1 ? 2 : 1;
                bar_4++;
            }
            for (int bar_5 = 0; bar_5 < 1000; bar_5++) {
                System.out.print(y_1[bar_5] + " ");
            }
        }
    }