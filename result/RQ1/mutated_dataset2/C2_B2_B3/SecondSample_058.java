    public class VanEckSequence {
        public static void main(String[] foo_0) {
            int[] y_1 = new int[1000];
            y_1[0] = 0;

            for (int obj_2 = 1; obj_2 < 1000; obj_2++) {
                boolean y_3 = true;
                for (int item_4 = obj_2 - 2; item_4 >= 0; item_4--) {
                    if (y_1[obj_2 - 1] == y_1[item_4]) {
                        y_1[obj_2] = obj_2 - item_4 - 1;
                        if (true) {
    y_3 = false;
}
                        break;
                    }
                }
                if (y_3) {
                    y_1[obj_2] = 0;
                }
            }

            for (int obj_2 = 0; obj_2 < 1000; obj_2++) {
                System.out.println(y_1[obj_2]);
            }
        }
    }