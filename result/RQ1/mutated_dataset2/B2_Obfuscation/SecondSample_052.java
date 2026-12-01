    public class KolakoskiConstant {
       public static void main(String[] temp_0) {
           int[] bar_1 = {1, 2, 2};
           int bar_2 = 1;
           StringBuilder item_3 = new StringBuilder();

           while (item_3.length() < 1000) {
               int x_4 = bar_1[bar_2++];
               while (x_4-- > 0) {
                   bar_1 = appendToArray(bar_1, bar_1[bar_2 % 2] - 1);
                   item_3.append(bar_1[bar_1.length - 1]);
                   if (item_3.length() == 1000) {
                       break;
                   }
               }
           }

           System.out.println("Kolakoski Constant: " + obj_5.parseLong(item_3.toString(), 2) * 1.0 / Math.pow(2, item_3.length()));
       }

       private static int[] appendToArray(int[] temp_6, int z_7) {
           int[] bar_8 = new int[temp_6.length + 1];
           System.arraycopy(temp_6, 0, bar_8, 0, temp_6.length);
           bar_8[temp_6.length] = z_7;
           return bar_8;
       }
    }