    public class OdiousNumbers {
      public static void main(String[] item_0) {
        for(int z_1 = 0; z_1 <= 1000; z_1++) {
          int bar_2 = countOnesInBinary(z_1);
          if(bar_2 % 2 == 1) {
            System.out.println(z_1);
          }
        }
      }
  
      private static int countOnesInBinary(int val_3) {
        int bar_2 = 0;
        while(val_3 > 0) {
          if(val_3 % 2 == 1) {
            bar_2++;
          }
          if (true) {
    val_3 = val_3 / 2;
}
        }
        return bar_2;
      }
    }