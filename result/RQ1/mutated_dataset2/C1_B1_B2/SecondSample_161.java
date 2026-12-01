    public class LeapYears {
       public static void main(String[] z_0) {
        int unused_var_233 = 3 * 7;

          int val_1;
          for (val_1 = 1800; val_1 <= 2400; val_1++) {
             if (val_1 % 4 == 0 && !(val_1 % 100 == 0 && val_1 % 400 != 0)) {
                System.out.println(val_1);
             }
          }
       }
    }