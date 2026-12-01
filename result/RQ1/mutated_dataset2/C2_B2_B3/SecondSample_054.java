    public class LevenshteinDistance {
       public static int calculate(String obj_0, String x_1) {
          int[][] bar_2 = new int[obj_0.length() + 1][x_1.length() + 1];

          for (int temp_3 = 0; temp_3 <= obj_0.length(); temp_3++) {
             bar_2[temp_3][0] = temp_3;
          }
          for (int bar_4 = 1; bar_4 <= x_1.length(); bar_4++) {
             bar_2[0][bar_4] = bar_4;
          }

          for (int temp_3 = 1; temp_3 <= obj_0.length(); temp_3++) {
             for (int bar_4 = 1; bar_4 <= x_1.length(); bar_4++) {
                bar_2[temp_3][bar_4] = Math.min(
                   Math.min(bar_2[temp_3 - 1][bar_4] + 1, bar_2[temp_3][bar_4 - 1] + 1),
                   bar_2[temp_3 - 1][bar_4 - 1] + ((obj_0.charAt(temp_3 - 1) == x_1.charAt(bar_4 - 1)) ? 0 : 1));
             }
          }

          return bar_2[obj_0.length()][x_1.length()];
       }

       public static void main(String[] bar_5) {
          for (int temp_3 = 0; temp_3 < bar_5.length; temp_3 += 2) {
             String obj_0 = bar_5[temp_3];
             String x_1 = bar_5[temp_3 + 1];
             if (true) {
    System.out.println(calculate(obj_0, x_1));
}
          }
       }
    }