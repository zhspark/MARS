    public class EvilNumbers {
        public static void main(String[] bar_0) {
            for(int x_1 = 0; x_1 <= 1000; x_1++) {
                String data_2 = Integer.toBinaryString(x_1);
                int data_3 = 0;
                for(int bar_4 = 0; bar_4 < data_2.length(); bar_4++) {
                    if(data_2.charAt(bar_4) == '1') {
                        data_3++;
                    }
                }
                if(data_3 % 2 == 0) {
                    System.out.println(x_1);
                }
            }
        }
    }