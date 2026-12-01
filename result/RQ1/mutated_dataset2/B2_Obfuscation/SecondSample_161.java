    public class LeapYears {
       public static void main(String[] y_0) {
          int z_1;
          for (z_1 = 1800; z_1 <= 2400; z_1++) {
             if (z_1 % 4 == 0 && !(z_1 % 100 == 0 && z_1 % 400 != 0)) {
                System.out.println(z_1);
             }
          }
       }
    }