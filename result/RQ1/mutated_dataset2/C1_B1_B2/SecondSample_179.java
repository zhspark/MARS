    public class FibonacciNumbers {
        public static void main(String[] val_0) {
        int unused_var_350 = 3 * 7;

            int y_1 = 0, item_2 = 1, bar_3;
            System.out.println(y_1);

            for(int data_4=1; data_4<=30; data_4++) {
                bar_3 = y_1 + item_2;
                System.out.println(bar_3);
                y_1 = item_2;
                item_2 = bar_3;
            }
        }
    }