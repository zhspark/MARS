    public class OdiousNumbers {
      public static void main(String[] obj_0) {
        int unused_var_218 = 3 * 7;

        for(int temp_1 = 0; temp_1 <= 1000; temp_1++) {
          int foo_2 = countOnesInBinary(temp_1);
          if(foo_2 % 2 == 1) {
            System.out.println(temp_1);
          }
        }
      }
  
      private static int countOnesInBinary(int data_3) {
        int foo_2 = 0;
        while(data_3 > 0) {
          if(data_3 % 2 == 1) {
            foo_2++;
          }
          data_3 = data_3 / 2;
        }
        return foo_2;
      }
    }