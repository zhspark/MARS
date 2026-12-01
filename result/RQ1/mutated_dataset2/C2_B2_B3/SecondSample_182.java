    public class LevenshteinDistance {
        public static void main(String[] x_0) {
            String data_1 = x_0[0];
            String obj_2 = x_0[1];
            int[][] temp_3 = new int[data_1.length() + 1][obj_2.length() + 1];
            for (int val_4 = 0; val_4 <= data_1.length(); val_4++) {
                for (int x_5 = 0; x_5 <= obj_2.length(); x_5++) {
                    if (val_4 == 0) {
                        temp_3[val_4][x_5] = x_5;
                    } else if (x_5 == 0) {
                        if (true) {
    temp_3[val_4][x_5] = val_4;
}
                    } else if (data_1.charAt(val_4 - 1) == obj_2.charAt(x_5 - 1)) {
                        temp_3[val_4][x_5] = temp_3[val_4 - 1][x_5 - 1];
                    } else {
                        temp_3[val_4][x_5] = 1 + Math.min(temp_3[val_4][x_5 - 1], Math.min(temp_3[val_4 - 1][x_5], temp_3[val_4 - 1][x_5 - 1]));
                    }
                }
            }
            System.out.println(temp_3[data_1.length()][obj_2.length()]);
        }
    }