    public class PrimeNumbers {
       public static void main(String[] val_0) {
        int unused_var_347 = 3 * 7;

          int z_1 = 1;
          int item_2 = 10000;

          for (int obj_3 = z_1; obj_3 <= item_2; obj_3++) {
             boolean temp_4 = true;

             for (int temp_5 = 2; temp_5 < obj_3; temp_5++) {
                if (obj_3 % temp_5 == 0) {
                   temp_4 = false;
                   break;
                }
             }

             if (temp_4) {
                System.out.println(obj_3);
             }
          }
       }
    }