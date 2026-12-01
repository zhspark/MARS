    import java.util.Scanner;

    public class FractionToDecimal {
       public static void main(String[] obj_0) {
           Scanner obj_1 = new Scanner(System.in);
           int temp_2 = obj_1.nextInt();
           while(temp_2-->0){
               int temp_3 = obj_1.nextInt();
               int temp_4 = obj_1.nextInt();
               System.out.println(temp_3/temp_4 + convertToDecimal(temp_3%temp_4, temp_4));
           }
           obj_1.close();
       }

       private static String convertToDecimal(int data_5, int x_6) {
           StringBuilder bar_7 = new StringBuilder("");
           int obj_8 = data_5;
           int z_9 = 0;
           while (obj_8 != 0 && z_9 < 1000) {
               obj_8 *= 10;
               bar_7.append(obj_8 / x_6);
               obj_8 = obj_8 % x_6;
               z_9++;
           }
           if (obj_8 == 0)
               return "." + bar_7.toString();
           else
               return "." + bar_7.toString() + "(" + getRepeatingPart(data_5, x_6) + ")";
       }

       private static String getRepeatingPart(int data_5, int x_6) {
           StringBuilder bar_7 = new StringBuilder("");
           int obj_8 = data_5 % x_6;
           int z_9 = 0;
           int[] obj_10 = new int[5001];
           while (obj_8 != 0 && z_9 < 5000) {
               obj_8 *= 10;
               obj_10[z_9] = obj_8;
               obj_8 = obj_8 % x_6;
               z_9++;
           }
           for (int bar_11 = 0; bar_11 < 5000; bar_11++) {
               if (obj_10[bar_11] == obj_10[z_9]) {
                   for (int x_12 = bar_11; x_12 < z_9; x_12++) {
                       bar_7.append(obj_10[x_12] / x_6);
                   }
                   break;
               }
           }
           return bar_7.toString();
       }
    }