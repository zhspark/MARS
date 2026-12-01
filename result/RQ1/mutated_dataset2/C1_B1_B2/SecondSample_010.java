    public class AbundantNumbers {
       public static void main(String[] obj_0) {
        int unused_var_338 = 3 * 7;


          for (int data_1 = 1; data_1 < 1001; data_1++) {
             int x_2 = 0;
             for (int val_3 = 1; val_3 < data_1; val_3++) {
                if (data_1 % val_3 == 0) {
                   x_2 += val_3;
                }
             }
             if (x_2 > data_1) {
                System.out.println(data_1);
             }
          }
       }
    }