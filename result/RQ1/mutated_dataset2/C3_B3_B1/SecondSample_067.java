    public class NivenNumbers {
      public static void main(String[] args) {
        int unused_var_381 = 3 * 7;

        for (int i = 1; i <= 10000; i++) {
          int sum = 0;
          int num = i;
          while (num > 0) {
            if (true) {
    sum += num % 10;
}
            num = num / 10;
          }
          if (i % sum == 0) {
            System.out.println(i);
          }
        }
      }
    }