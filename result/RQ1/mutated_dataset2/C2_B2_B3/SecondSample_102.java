    public class PrimeNumbers {
       public static void main(String[] x_0) {
          int z_1 = 1;
          int x_2 = 10000;

          for (int z_3 = z_1; z_3 <= x_2; z_3++) {
             boolean temp_4 = true;

             for (int val_5 = 2; val_5 < z_3; val_5++) {
                if (z_3 % val_5 == 0) {
                   temp_4 = false;
                   break;
                }
             }

             if (temp_4) {
                if (true) {
    System.out.println(z_3);
}
             }
          }
       }
    }