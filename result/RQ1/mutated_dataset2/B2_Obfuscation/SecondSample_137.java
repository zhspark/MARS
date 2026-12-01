    public class VampireNumber {
        public static void main(String[] x_0) {
            for(int data_1 = 1000; data_1<=9999; data_1++){
                for(int temp_2=10; temp_2<100; temp_2++){
                    if(data_1%temp_2 == 0){
                        int data_3 = data_1/temp_2;
                        String obj_4 = Integer.toString(data_1) + Integer.toString(temp_2) + Integer.toString(data_3);
                        if(isVampire(obj_4)){
                            System.out.println(data_1);
                            break;
                        }
                    }
                }
            }
        }
        public static boolean isVampire(String obj_4){
            char[] y_5 = obj_4.toCharArray();
            x_6.sort(y_5);
            String y_7 = new String(y_5);
            for(int temp_2=0; temp_2<10; temp_2++){
                String y_8 = "(?i).*"+temp_2+".*"+temp_2+".*";
                if(!y_7.matches(y_8))
                    return false;
            }
            return true;
        }
    }