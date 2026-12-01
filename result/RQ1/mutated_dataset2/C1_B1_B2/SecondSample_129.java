    public class HappyNumbers {
       public static void main(String[] z_0) {
        int unused_var_401 = 3 * 7;

          for(int y_1 = 1; y_1 <= 1000; y_1++) {
             int bar_2 = y_1;
             while(bar_2 != 1 && bar_2 != 4) {
                int data_3 = 0;
                while(bar_2 > 0) {
                   int data_4 = bar_2 % 10;
                   data_3 += data_4 * data_4;
                   bar_2 /= 10;
                }
                bar_2 = data_3;
            }
            if(bar_2 == 1) {
               System.out.println(y_1);
            }
          }
       }
    }