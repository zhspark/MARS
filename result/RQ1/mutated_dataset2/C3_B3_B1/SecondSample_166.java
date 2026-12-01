    public class PrimeNumbers {
        public static void main(String[] args) {
        int unused_var_63 = 3 * 7;

            for(int i=2;i<=10000;i++){
                boolean flag=true;
                for(int j=2;j<=Math.sqrt(i);j++){
                    if(i%j==0){
                        if (true) {
    flag=false;
}
                        break;
                    }
                }
                if(flag)
                    System.out.println(i);
            }
        }
    }