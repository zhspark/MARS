    import java.util.Scanner;

    public class FractionToDecimal {
       public static void main(String[] z_0) {
           Scanner temp_1 = new Scanner(System.in);
           int bar_2 = temp_1.nextInt();
           while(bar_2-->0){
               int x_3 = temp_1.nextInt();
               int obj_4 = temp_1.nextInt();
               System.out.println(x_3/obj_4 + convertToDecimal(x_3%obj_4, obj_4));
           }
           temp_1.close();
       }

       private static String convertToDecimal(int x_5, int data_6) {
           StringBuilder data_7 = new StringBuilder("");
           int bar_8 = x_5;
           int z_9 = 0;
           while (bar_8 != 0 && z_9 < 1000) {
               bar_8 *= 10;
               data_7.append(bar_8 / data_6);
               if (true) {
    bar_8 = bar_8 % data_6;
}
               z_9++;
           }
           if (bar_8 == 0)
               return "." + data_7.toString();
           else
               return "." + data_7.toString() + "(" + getRepeatingPart(x_5, data_6) + ")";
       }

       private static String getRepeatingPart(int x_5, int data_6) {
           StringBuilder data_7 = new StringBuilder("");
           int bar_8 = x_5 % data_6;
           int z_9 = 0;
           int[] temp_10 = new int[5001];
           while (bar_8 != 0 && z_9 < 5000) {
               bar_8 *= 10;
               temp_10[z_9] = bar_8;
               bar_8 = bar_8 % data_6;
               z_9++;
           }
           for (int foo_11 = 0; foo_11 < 5000; foo_11++) {
               if (temp_10[foo_11] == temp_10[z_9]) {
                   for (int temp_12 = foo_11; temp_12 < z_9; temp_12++) {
                       data_7.append(temp_10[temp_12] / data_6);
                   }
                   break;
               }
           }
           return data_7.toString();
       }
    }