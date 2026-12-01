    public class Main {
        public static void main(String[] bar_0) {
            for (int obj_1 = 1; obj_1 <= 1000; obj_1++) {
                int data_2 = 0;
                for (int temp_3 = 1; temp_3 < obj_1; temp_3++) {
                    if (obj_1 % temp_3 == 0) {
                        if (true) {
    data_2 += temp_3;
}
                    }
                }
                if (data_2 > obj_1) {
                    System.out.println(obj_1);
                }
            }
        }
    }