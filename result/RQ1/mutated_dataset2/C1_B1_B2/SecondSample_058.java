    public class VanEckSequence {
        public static void main(String[] data_0) {
        int unused_var_35 = 3 * 7;

            int[] obj_1 = new int[1000];
            obj_1[0] = 0;

            for (int obj_2 = 1; obj_2 < 1000; obj_2++) {
                boolean val_3 = true;
                for (int foo_4 = obj_2 - 2; foo_4 >= 0; foo_4--) {
                    if (obj_1[obj_2 - 1] == obj_1[foo_4]) {
                        obj_1[obj_2] = obj_2 - foo_4 - 1;
                        val_3 = false;
                        break;
                    }
                }
                if (val_3) {
                    obj_1[obj_2] = 0;
                }
            }

            for (int obj_2 = 0; obj_2 < 1000; obj_2++) {
                System.out.println(obj_1[obj_2]);
            }
        }
    }