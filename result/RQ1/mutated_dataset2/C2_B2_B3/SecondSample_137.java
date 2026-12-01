    public class VampireNumber {
        public static void main(String[] val_0) {
            for(int data_1 = 1000; data_1<=9999; data_1++){
                for(int x_2=10; x_2<100; x_2++){
                    if(data_1%x_2 == 0){
                        int y_3 = data_1/x_2;
                        String x_4 = Integer.toString(data_1) + Integer.toString(x_2) + Integer.toString(y_3);
                        if(isVampire(x_4)){
                            if (true) {
    System.out.println(data_1);
}
                            break;
                        }
                    }
                }
            }
        }
        public static boolean isVampire(String x_4){
            char[] temp_5 = x_4.toCharArray();
            x_6.sort(temp_5);
            String data_7 = new String(temp_5);
            for(int x_2=0; x_2<10; x_2++){
                String x_8 = "(?i).*"+x_2+".*"+x_2+".*";
                if(!data_7.matches(x_8))
                    return false;
            }
            return true;
        }
    }