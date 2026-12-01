    public class VanEckSequence {
        public static void main(String[] y_0) {
            int[] data_1 = new int[1000];
            data_1[0] = 0;

            for (int temp_2 = 1; temp_2 < 1000; temp_2++) {
                boolean data_3 = true;
                for (int y_4 = temp_2 - 2; y_4 >= 0; y_4--) {
                    if (data_1[temp_2 - 1] == data_1[y_4]) {
                        data_1[temp_2] = temp_2 - y_4 - 1;
                        data_3 = false;
                        break;
                    }
                }
                if (data_3) {
                    data_1[temp_2] = 0;
                }
            }

            for (int temp_2 = 0; temp_2 < 1000; temp_2++) {
                System.out.println(data_1[temp_2]);
            }
        }
    }