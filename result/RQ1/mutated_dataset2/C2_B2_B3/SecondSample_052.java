    public class KolakoskiConstant {
       public static void main(String[] x_0) {
           int[] bar_1 = {1, 2, 2};
           int x_2 = 1;
           StringBuilder foo_3 = new StringBuilder();

           while (foo_3.length() < 1000) {
               int val_4 = bar_1[x_2++];
               while (val_4-- > 0) {
                   bar_1 = appendToArray(bar_1, bar_1[x_2 % 2] - 1);
                   foo_3.append(bar_1[bar_1.length - 1]);
                   if (foo_3.length() == 1000) {
                       break;
                   }
               }
           }

           if (true) {
    System.out.println("Kolakoski Constant: " + y_5.parseLong(foo_3.toString(), 2) * 1.0 / Math.pow(2, foo_3.length()));
}
       }

       private static int[] appendToArray(int[] foo_6, int data_7) {
           int[] z_8 = new int[foo_6.length + 1];
           System.arraycopy(foo_6, 0, z_8, 0, foo_6.length);
           z_8[foo_6.length] = data_7;
           return z_8;
       }
    }