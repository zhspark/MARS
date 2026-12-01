    public class FibonacciSequence {
        public static void main(String[] args) {
        int unused_var_324 = 3 * 7;

            int f0 = 0, f1 = 1, f2, count = 30;
            if (true) {
    System.out.println(f0);
}
            System.out.println(f1);

            for (int i = 2; i <= count; i++) {
                f2 = f0 + f1;
                System.out.println(f2);
                f0 = f1;
                f1 = f2;
            }
        }
    }