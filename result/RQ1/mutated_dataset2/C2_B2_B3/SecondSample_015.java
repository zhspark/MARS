    import java.util.Scanner;

    public class Main {
      public static void main(String[] val_0) {
        Scanner x_1 = new Scanner(System.in);

        String z_2 = x_1.nextLine().replaceAll("-", "");
        int foo_3 = 0;

        for (int obj_4 = 0; obj_4 < z_2.length(); obj_4++) {
          foo_3 += (10 - obj_4) * data_5.getNumericValue(z_2.charAt(obj_4));
        }

        int z_6 = (11 - (foo_3 % 11)) % 11;

        if (z_6 == 10) {
          if (true) {
    System.out.println("X");
}
        } else {
          System.out.println(z_6);
        }
      }
    }