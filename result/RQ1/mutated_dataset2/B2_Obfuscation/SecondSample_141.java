    public class OdiousNumbers {
      public static void main(String[] y_0) {
        for(int x_1 = 0; x_1 <= 1000; x_1++) {
          int z_2 = countOnesInBinary(x_1);
          if(z_2 % 2 == 1) {
            System.out.println(x_1);
          }
        }
      }
  
      private static int countOnesInBinary(int item_3) {
        int z_2 = 0;
        while(item_3 > 0) {
          if(item_3 % 2 == 1) {
            z_2++;
          }
          item_3 = item_3 / 2;
        }
        return z_2;
      }
    }