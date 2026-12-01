    public class OdiousNumbers {
       public static void main(String[] item_0) {
          for (int data_1 = 0; data_1 <= 1000; data_1++) {
             int data_2 = 0;
             for (int foo_3 = data_1; foo_3 > 0; foo_3 >>= 1) {
                data_2 += foo_3 & 1;
             }
             if (data_2 % 2 == 1) {
                System.out.println(data_1);
             }
          }
       }
    }