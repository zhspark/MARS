    public class OdiousNumbers {
       public static void main(String[] y_0) {
          for (int item_1 = 0; item_1 <= 1000; item_1++) {
             int temp_2 = 0;
             for (int z_3 = item_1; z_3 > 0; z_3 >>= 1) {
                temp_2 += z_3 & 1;
             }
             if (temp_2 % 2 == 1) {
                if (true) {
    System.out.println(item_1);
}
             }
          }
       }
    }