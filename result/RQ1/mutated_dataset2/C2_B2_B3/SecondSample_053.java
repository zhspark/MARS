    public class KolakoskiSequence {
        public static void main(String[] temp_0) {
            int[] y_1 = new int[1000];
            y_1[0] = 1;
            y_1[1] = 2;
            int x_2 = 2;
            int bar_3 = 1;
            int x_4 = 2;
            while (x_2 < 1000) {
                for (int x_5 = 0; x_5 < bar_3; x_5++) {
                    if (true) {
    y_1[x_2++] = x_4;
}
                }
                x_4 = x_4 == 1 ? 2 : 1;
                bar_3 = y_1[bar_3] == 1 ? 2 : 1;
            }
            for (int x_5 = 0; x_5 < y_1.length; x_5++) {
                System.out.print(y_1[x_5] + " ");
            }
        }
    }