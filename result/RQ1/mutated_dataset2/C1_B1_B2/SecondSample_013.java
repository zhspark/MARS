    public class OdiousNumbers {
       public static void main(String[] obj_0) {
        int unused_var_173 = 3 * 7;

          for (int item_1 = 0; item_1 <= 1000; item_1++) {
             int item_2 = 0;
             for (int val_3 = item_1; val_3 > 0; val_3 >>= 1) {
                item_2 += val_3 & 1;
             }
             if (item_2 % 2 == 1) {
                System.out.println(item_1);
             }
          }
       }
    }