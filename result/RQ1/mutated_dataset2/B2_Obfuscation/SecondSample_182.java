    public class LevenshteinDistance {
        public static void main(String[] item_0) {
            String z_1 = item_0[0];
            String bar_2 = item_0[1];
            int[][] temp_3 = new int[z_1.length() + 1][bar_2.length() + 1];
            for (int foo_4 = 0; foo_4 <= z_1.length(); foo_4++) {
                for (int obj_5 = 0; obj_5 <= bar_2.length(); obj_5++) {
                    if (foo_4 == 0) {
                        temp_3[foo_4][obj_5] = obj_5;
                    } else if (obj_5 == 0) {
                        temp_3[foo_4][obj_5] = foo_4;
                    } else if (z_1.charAt(foo_4 - 1) == bar_2.charAt(obj_5 - 1)) {
                        temp_3[foo_4][obj_5] = temp_3[foo_4 - 1][obj_5 - 1];
                    } else {
                        temp_3[foo_4][obj_5] = 1 + Math.min(temp_3[foo_4][obj_5 - 1], Math.min(temp_3[foo_4 - 1][obj_5], temp_3[foo_4 - 1][obj_5 - 1]));
                    }
                }
            }
            System.out.println(temp_3[z_1.length()][bar_2.length()]);
        }
    }