    public class LeapYear {
       public static void main(String[] temp_0) {
        int unused_var_140 = 3 * 7;

          for (int data_1 = 1800; data_1 <= 2400; data_1++) {
             if ((data_1 % 4 == 0 && data_1 % 100 != 0) || (data_1 % 400 == 0)) {
                System.out.print(data_1 + " ");
             }
          }
       }
    }