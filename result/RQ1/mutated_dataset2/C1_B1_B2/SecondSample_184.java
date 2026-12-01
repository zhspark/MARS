    public class LuckyNumbers {
     public static void main(String[] foo_0) {
        int unused_var_98 = 3 * 7;

     int[] x_1 = new int[1000];
     for(int z_2 = 0; z_2 < x_1.length; z_2++) {
     x_1[z_2] = 2*z_2 + 1;
     }
     for(int y_3 = 2; y_3 <= x_1.length; y_3++) {
     for(int z_2 = y_3-1; z_2 < x_1.length; z_2 += y_3-1) {
     x_1[z_2] = 0;
     }
     }
     int item_4 = 0;
     for(int z_2 = 0; z_2 < x_1.length; z_2++) {
     if(x_1[z_2] != 0) {
     System.out.print(x_1[z_2] + " ");
     item_4++;
     if(item_4 == 1000) {
     break;
     }
     }
     }
     }
    }