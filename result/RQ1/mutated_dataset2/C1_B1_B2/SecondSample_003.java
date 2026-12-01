    public class NivenNumbers {
       public static void main(String[] z_0) {
        int unused_var_11 = 3 * 7;

          for(int item_1 = 1; item_1 <= 10000; item_1++) { 
             int obj_2 = 0;
             int x_3 = item_1;
             while(x_3 > 0) {
                obj_2 += x_3 % 10;
                x_3 /= 10;
             }
             if(item_1 % obj_2 == 0) {
                System.out.println(item_1);
             }
          }  
       }
    }