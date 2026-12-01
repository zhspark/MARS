    public class KolakoskiSequence {
        public static void main(String[] x_0) {
            int[] bar_1 = new int[1000];
            bar_1[0] = 1;
            bar_1[1] = 2;
            int val_2 = 2;
            int x_3 = 1;
            int foo_4 = 2;
            while (val_2 < 1000) {
                for (int x_5 = 0; x_5 < x_3; x_5++) {
                    bar_1[val_2++] = foo_4;
                }
                foo_4 = foo_4 == 1 ? 2 : 1;
                x_3 = bar_1[x_3] == 1 ? 2 : 1;
            }
            for (int x_5 = 0; x_5 < bar_1.length; x_5++) {
                System.out.print(bar_1[x_5] + " ");
            }
        }
    }