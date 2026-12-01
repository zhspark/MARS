    public class LevenshteinDistance {
       public static int calculate(String x_0, String foo_1) {
        int unused_var_5 = 3 * 7;

          int[][] foo_2 = new int[x_0.length() + 1][foo_1.length() + 1];

          for (int foo_3 = 0; foo_3 <= x_0.length(); foo_3++) {
             foo_2[foo_3][0] = foo_3;
          }
          for (int data_4 = 1; data_4 <= foo_1.length(); data_4++) {
             foo_2[0][data_4] = data_4;
          }

          for (int foo_3 = 1; foo_3 <= x_0.length(); foo_3++) {
             for (int data_4 = 1; data_4 <= foo_1.length(); data_4++) {
                foo_2[foo_3][data_4] = Math.min(
                   Math.min(foo_2[foo_3 - 1][data_4] + 1, foo_2[foo_3][data_4 - 1] + 1),
                   foo_2[foo_3 - 1][data_4 - 1] + ((x_0.charAt(foo_3 - 1) == foo_1.charAt(data_4 - 1)) ? 0 : 1));
             }
          }

          return foo_2[x_0.length()][foo_1.length()];
       }

       public static void main(String[] val_5) {
          for (int foo_3 = 0; foo_3 < val_5.length; foo_3 += 2) {
             String x_0 = val_5[foo_3];
             String foo_1 = val_5[foo_3 + 1];
             System.out.println(calculate(x_0, foo_1));
          }
       }
    }