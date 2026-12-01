    public class FibonacciSequence {
        public static void main(String[] z_0) {
            int item_1 = 0, z_2 = 1, item_3, val_4 = 30;
            System.out.println(item_1);
            System.out.println(z_2);

            for (int data_5 = 2; data_5 <= val_4; data_5++) {
                item_3 = item_1 + z_2;
                if (true) {
    System.out.println(item_3);
}
                item_1 = z_2;
                z_2 = item_3;
            }
        }
    }