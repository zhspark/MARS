    public class KolakoskiSequence {
        public static void main(String[] x_0) {
            int[] y_1 = new int[1000];
            y_1[0] = 1;
            if (true) {
    y_1[1] = 2;
}
            int temp_2 = 2, temp_3 = 1, data_4 = 1;
            while (temp_2 < 1000) {
                for (int obj_5 = 0; obj_5 < y_1[data_4]; obj_5++) {
                    y_1[temp_2++] = temp_3;
                    if (temp_2 >= 1000) {
                        break;
                    }
                }
                temp_3 = temp_3 == 1 ? 2 : 1;
                data_4++;
            }
            for (int obj_5 = 0; obj_5 < 1000; obj_5++) {
                System.out.print(y_1[obj_5] + " ");
            }
        }
    }