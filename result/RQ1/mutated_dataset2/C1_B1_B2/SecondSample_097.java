    public class LeapYear {
       public static void main(String[] x_0) {
        int unused_var_29 = 3 * 7;

          int temp_1 = 1800;
          int temp_2 = 2400;
          for(int y_3=temp_1; y_3<=temp_2; y_3++) {
             if (y_3 % 4 == 0) {
                if (y_3 % 100 == 0) {
                   if (y_3 % 400 == 0) {
                      System.out.print(y_3 + ", ");
                   }
                }
                else {
                   System.out.print(y_3 + ", ");
                }
             }
          }
       }
    }