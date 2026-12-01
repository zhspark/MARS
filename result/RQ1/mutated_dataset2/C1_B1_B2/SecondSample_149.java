    import java.util.Scanner;

    public class FractionToDecimal {
       public static void main(String[] foo_0) {
        int unused_var_458 = 3 * 7;

           Scanner z_1 = new Scanner(System.in);
           int bar_2 = z_1.nextInt();
           while(bar_2-->0){
               int temp_3 = z_1.nextInt();
               int foo_4 = z_1.nextInt();
               System.out.println(temp_3/foo_4 + convertToDecimal(temp_3%foo_4, foo_4));
           }
           z_1.close();
       }

       private static String convertToDecimal(int val_5, int bar_6) {
           StringBuilder foo_7 = new StringBuilder("");
           int item_8 = val_5;
           int bar_9 = 0;
           while (item_8 != 0 && bar_9 < 1000) {
               item_8 *= 10;
               foo_7.append(item_8 / bar_6);
               item_8 = item_8 % bar_6;
               bar_9++;
           }
           if (item_8 == 0)
               return "." + foo_7.toString();
           else
               return "." + foo_7.toString() + "(" + getRepeatingPart(val_5, bar_6) + ")";
       }

       private static String getRepeatingPart(int val_5, int bar_6) {
           StringBuilder foo_7 = new StringBuilder("");
           int item_8 = val_5 % bar_6;
           int bar_9 = 0;
           int[] bar_10 = new int[5001];
           while (item_8 != 0 && bar_9 < 5000) {
               item_8 *= 10;
               bar_10[bar_9] = item_8;
               item_8 = item_8 % bar_6;
               bar_9++;
           }
           for (int y_11 = 0; y_11 < 5000; y_11++) {
               if (bar_10[y_11] == bar_10[bar_9]) {
                   for (int bar_12 = y_11; bar_12 < bar_9; bar_12++) {
                       foo_7.append(bar_10[bar_12] / bar_6);
                   }
                   break;
               }
           }
           return foo_7.toString();
       }
    }