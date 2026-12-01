    public class PrimeNumbers {
        public static void main(String[] obj_0) {
        int unused_var_62 = 3 * 7;

            for(int bar_1=2;bar_1<=10000;bar_1++){
                boolean data_2=true;
                for(int foo_3=2;foo_3<=Math.sqrt(bar_1);foo_3++){
                    if(bar_1%foo_3==0){
                        data_2=false;
                        break;
                    }
                }
                if(data_2)
                    System.out.println(bar_1);
            }
        }
    }