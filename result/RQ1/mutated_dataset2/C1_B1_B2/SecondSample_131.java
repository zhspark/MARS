    public class NivenNumbers {
       public static void main(String[] temp_0) {
        int unused_var_56 = 3 * 7;

          for(int y_1=1; y_1<=10000; y_1++){
             int val_2 = 0;
             int temp_3 = y_1;
             while(temp_3 != 0){
                int foo_4 = temp_3 % 10;
                val_2 += foo_4;
                temp_3 /= 10;
             }
             if(y_1 % val_2 == 0){
                System.out.println(y_1);
             }
          }
       }
    }