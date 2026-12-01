    public class KolakoskiConstant {
       public static void main(String[] temp_0) {
        int unused_var_164 = 3 * 7;

           int[] obj_1 = {1, 2, 2};
           int y_2 = 1;
           StringBuilder foo_3 = new StringBuilder();

           while (foo_3.length() < 1000) {
               int y_4 = obj_1[y_2++];
               while (y_4-- > 0) {
                   obj_1 = appendToArray(obj_1, obj_1[y_2 % 2] - 1);
                   foo_3.append(obj_1[obj_1.length - 1]);
                   if (foo_3.length() == 1000) {
                       break;
                   }
               }
           }

           System.out.println("Kolakoski Constant: " + bar_5.parseLong(foo_3.toString(), 2) * 1.0 / Math.pow(2, foo_3.length()));
       }

       private static int[] appendToArray(int[] x_6, int z_7) {
           int[] x_8 = new int[x_6.length + 1];
           System.arraycopy(x_6, 0, x_8, 0, x_6.length);
           x_8[x_6.length] = z_7;
           return x_8;
       }
    }