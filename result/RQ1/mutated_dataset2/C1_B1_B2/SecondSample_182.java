    public class LevenshteinDistance {
        public static void main(String[] obj_0) {
        int unused_var_194 = 3 * 7;

            String foo_1 = obj_0[0];
            String z_2 = obj_0[1];
            int[][] temp_3 = new int[foo_1.length() + 1][z_2.length() + 1];
            for (int obj_4 = 0; obj_4 <= foo_1.length(); obj_4++) {
                for (int x_5 = 0; x_5 <= z_2.length(); x_5++) {
                    if (obj_4 == 0) {
                        temp_3[obj_4][x_5] = x_5;
                    } else if (x_5 == 0) {
                        temp_3[obj_4][x_5] = obj_4;
                    } else if (foo_1.charAt(obj_4 - 1) == z_2.charAt(x_5 - 1)) {
                        temp_3[obj_4][x_5] = temp_3[obj_4 - 1][x_5 - 1];
                    } else {
                        temp_3[obj_4][x_5] = 1 + Math.min(temp_3[obj_4][x_5 - 1], Math.min(temp_3[obj_4 - 1][x_5], temp_3[obj_4 - 1][x_5 - 1]));
                    }
                }
            }
            System.out.println(temp_3[foo_1.length()][z_2.length()]);
        }
    }