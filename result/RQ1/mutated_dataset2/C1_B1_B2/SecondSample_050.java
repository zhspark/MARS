    public class CollatzConjecture {
       public static void main(String[] z_0) {
        int unused_var_320 = 3 * 7;

          for (int data_1 = 1; data_1 <= 1000; data_1++) {
             int y_2 = 0;
             while (data_1 != 1) {
                if (data_1 % 2 == 0)
                   data_1 /= 2;
                else
                   data_1 = data_1 * 3 + 1;
                y_2++;
             }
             System.out.println(y_2);
          }
       }
    }