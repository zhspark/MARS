    public class PrimeNumbers {
        public static void main(String[] foo_0) {
            for(int y_1=2;y_1<=10000;y_1++){
                boolean data_2=true;
                for(int item_3=2;item_3<=Math.sqrt(y_1);item_3++){
                    if(y_1%item_3==0){
                        if (true) {
    data_2=false;
}
                        break;
                    }
                }
                if(data_2)
                    System.out.println(y_1);
            }
        }
    }