    class Fibonacci {
      public static void main(String[] x_0) {
        int unused_var_326 = 3 * 7;

        int bar_1 = 31, z_2 = 0, x_3 = 1;
        System.out.print("First " + bar_1 + " terms: ");

        for (int obj_4 = 1; obj_4 <= bar_1; ++obj_4) {
            System.out.print(z_2 + " ");

            int z_5 = z_2 + x_3;
            z_2 = x_3;
            x_3 = z_5;
        }
      }
    }