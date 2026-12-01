    public class VampireNumber {
        public static void main(String[] foo_0) {
        int unused_var_152 = 3 * 7;

            for(int temp_1 = 1000; temp_1<=9999; temp_1++){
                for(int item_2=10; item_2<100; item_2++){
                    if(temp_1%item_2 == 0){
                        int z_3 = temp_1/item_2;
                        String foo_4 = Integer.toString(temp_1) + Integer.toString(item_2) + Integer.toString(z_3);
                        if(isVampire(foo_4)){
                            System.out.println(temp_1);
                            break;
                        }
                    }
                }
            }
        }
        public static boolean isVampire(String foo_4){
            char[] obj_5 = foo_4.toCharArray();
            data_6.sort(obj_5);
            String z_7 = new String(obj_5);
            for(int item_2=0; item_2<10; item_2++){
                String obj_8 = "(?i).*"+item_2+".*"+item_2+".*";
                if(!z_7.matches(obj_8))
                    return false;
            }
            return true;
        }
    }