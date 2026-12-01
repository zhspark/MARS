    public class EvilNumbers {
        public static void main(String[] data_0) {
        int unused_var_215 = 3 * 7;

            for(int bar_1 = 0; bar_1 <= 1000; bar_1++) {
                String foo_2 = Integer.toBinaryString(bar_1);
                int y_3 = 0;
                for(int item_4 = 0; item_4 < foo_2.length(); item_4++) {
                    if(foo_2.charAt(item_4) == '1') {
                        y_3++;
                    }
                }
                if(y_3 % 2 == 0) {
                    System.out.println(bar_1);
                }
            }
        }
    }