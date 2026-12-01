    public class HappyNumbers {
       public static void main(String[] y_0) {
          for(int item_1 = 1; item_1 <= 1000; item_1++) {
             int x_2 = item_1;
             while(x_2 != 1 && x_2 != 4) {
                int val_3 = 0;
                while(x_2 > 0) {
                   int foo_4 = x_2 % 10;
                   val_3 += foo_4 * foo_4;
                   x_2 /= 10;
                }
                x_2 = val_3;
            }
            if(x_2 == 1) {
               System.out.println(item_1);
            }
          }
       }
    }