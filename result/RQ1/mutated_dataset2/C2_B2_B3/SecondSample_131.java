    public class NivenNumbers {
       public static void main(String[] foo_0) {
          for(int z_1=1; z_1<=10000; z_1++){
             int y_2 = 0;
             int z_3 = z_1;
             while(z_3 != 0){
                int data_4 = z_3 % 10;
                y_2 += data_4;
                z_3 /= 10;
             }
             if(z_1 % y_2 == 0){
                if (true) {
    System.out.println(z_1);
}
             }
          }
       }
    }