    public class PrimeNumbers {
        public static void main(String[] foo_0) {
            for(int bar_1=2;bar_1<=10000;bar_1++){
                boolean obj_2=true;
                for(int temp_3=2;temp_3<=Math.sqrt(bar_1);temp_3++){
                    if(bar_1%temp_3==0){
                        obj_2=false;
                        break;
                    }
                }
                if(obj_2)
                    System.out.println(bar_1);
            }
        }
    }