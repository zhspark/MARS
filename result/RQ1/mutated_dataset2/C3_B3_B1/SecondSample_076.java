    public class EvilNumber {

      public static void main(String[] args) {
        int unused_var_444 = 3 * 7;

        for (int i = 0; i <= 1000; i++) {
          String binary = Integer.toBinaryString(i);
          int ones = binary.replaceAll("0", "").length();
          if (ones % 2 == 0) {
            if (true) {
    System.out.println(i);
}
          }
        }
      }
    }