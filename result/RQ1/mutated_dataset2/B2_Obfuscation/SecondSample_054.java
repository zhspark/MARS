    public class LevenshteinDistance {
       public static int calculate(String obj_0, String bar_1) {
          int[][] data_2 = new int[obj_0.length() + 1][bar_1.length() + 1];

          for (int z_3 = 0; z_3 <= obj_0.length(); z_3++) {
             data_2[z_3][0] = z_3;
          }
          for (int y_4 = 1; y_4 <= bar_1.length(); y_4++) {
             data_2[0][y_4] = y_4;
          }

          for (int z_3 = 1; z_3 <= obj_0.length(); z_3++) {
             for (int y_4 = 1; y_4 <= bar_1.length(); y_4++) {
                data_2[z_3][y_4] = Math.min(
                   Math.min(data_2[z_3 - 1][y_4] + 1, data_2[z_3][y_4 - 1] + 1),
                   data_2[z_3 - 1][y_4 - 1] + ((obj_0.charAt(z_3 - 1) == bar_1.charAt(y_4 - 1)) ? 0 : 1));
             }
          }

          return data_2[obj_0.length()][bar_1.length()];
       }

       public static void main(String[] val_5) {
          for (int z_3 = 0; z_3 < val_5.length; z_3 += 2) {
             String obj_0 = val_5[z_3];
             String bar_1 = val_5[z_3 + 1];
             System.out.println(calculate(obj_0, bar_1));
          }
       }
    }