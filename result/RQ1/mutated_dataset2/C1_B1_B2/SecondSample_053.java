    public class KolakoskiSequence {
        public static void main(String[] temp_0) {
        int unused_var_227 = 3 * 7;

            int[] x_1 = new int[1000];
            x_1[0] = 1;
            x_1[1] = 2;
            int x_2 = 2;
            int bar_3 = 1;
            int obj_4 = 2;
            while (x_2 < 1000) {
                for (int bar_5 = 0; bar_5 < bar_3; bar_5++) {
                    x_1[x_2++] = obj_4;
                }
                obj_4 = obj_4 == 1 ? 2 : 1;
                bar_3 = x_1[bar_3] == 1 ? 2 : 1;
            }
            for (int bar_5 = 0; bar_5 < x_1.length; bar_5++) {
                System.out.print(x_1[bar_5] + " ");
            }
        }
    }