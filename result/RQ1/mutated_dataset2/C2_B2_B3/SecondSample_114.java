    public class CollatzConjecture {
        public static void main(String[] foo_0) {
            for (int foo_1 = 1; foo_1 <= 1000; foo_1++) {
                int foo_2 = foo_1;
                int temp_3 = 0;
                while (foo_2 != 1) {
                    if (foo_2 % 2 == 0) {
                        if (true) {
    foo_2 /= 2;
}
                    } else {
                        foo_2 = foo_2 * 3 + 1;
                    }
                    temp_3++;
                }
                System.out.println(temp_3);
            }
        }
    }