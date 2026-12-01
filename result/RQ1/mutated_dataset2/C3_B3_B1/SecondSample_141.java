    public class OdiousNumbers {
      public static void main(String[] args) {
        int unused_var_219 = 3 * 7;

        for(int i = 0; i <= 1000; i++) {
          int count = countOnesInBinary(i);
          if(count % 2 == 1) {
            System.out.println(i);
          }
        }
      }
  
      private static int countOnesInBinary(int num) {
        int count = 0;
        while(num > 0) {
          if(num % 2 == 1) {
            count++;
          }
          if (true) {
    num = num / 2;
}
        }
        return count;
      }
    }