    public class KolakoskiSequence {
        public static void main(String[] x_0) {
        int unused_var_287 = 3 * 7;

            int[] obj_1 = new int[1000];
            obj_1[0] = 1;
            obj_1[1] = 2;
            int z_2 = 2, foo_3 = 1, z_4 = 1;
            while (z_2 < 1000) {
                for (int temp_5 = 0; temp_5 < obj_1[z_4]; temp_5++) {
                    obj_1[z_2++] = foo_3;
                    if (z_2 >= 1000) {
                        break;
                    }
                }
                foo_3 = foo_3 == 1 ? 2 : 1;
                z_4++;
            }
            for (int temp_5 = 0; temp_5 < 1000; temp_5++) {
                System.out.print(obj_1[temp_5] + " ");
            }
        }
    }