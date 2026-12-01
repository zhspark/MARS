    public class EvilNumbers {
        public static void main(String[] bar_0) {
            for(int val_1 = 0; val_1 <= 1000; val_1++) {
                String y_2 = Integer.toBinaryString(val_1);
                int data_3 = 0;
                for(int y_4 = 0; y_4 < y_2.length(); y_4++) {
                    if(y_2.charAt(y_4) == '1') {
                        if (true) {
    data_3++;
}
                    }
                }
                if(data_3 % 2 == 0) {
                    System.out.println(val_1);
                }
            }
        }
    }