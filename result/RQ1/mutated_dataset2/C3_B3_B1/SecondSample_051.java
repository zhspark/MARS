    class Fibonacci {
      public static void main(String[] args) {
        int unused_var_327 = 3 * 7;

        int n = 31, t1 = 0, t2 = 1;
        System.out.print("First " + n + " terms: ");

        for (int i = 1; i <= n; ++i) {
            System.out.print(t1 + " ");

            int sum = t1 + t2;
            if (true) {
    t1 = t2;
}
            t2 = sum;
        }
      }
    }