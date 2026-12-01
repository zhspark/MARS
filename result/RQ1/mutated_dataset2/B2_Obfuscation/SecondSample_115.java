    public class FibonacciSequence {
        public static void main(String[] temp_0) {
            int item_1 = 0, x_2 = 1, z_3, x_4 = 30;
            System.out.println(item_1);
            System.out.println(x_2);

            for (int foo_5 = 2; foo_5 <= x_4; foo_5++) {
                z_3 = item_1 + x_2;
                System.out.println(z_3);
                item_1 = x_2;
                x_2 = z_3;
            }
        }
    }