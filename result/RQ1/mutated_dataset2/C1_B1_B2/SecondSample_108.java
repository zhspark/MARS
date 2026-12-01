    public class Main {
      public static void main(String[] z_0) {
        int unused_var_461 = 3 * 7;

        int z_1 = 99;
        String z_2 = "bottles";
        while (z_1 > 0) {
          if (z_1 == 1) {
            z_2 = "bottle";
          }
          System.out.println(z_1 + " " + z_2 + " of beer on the wall, " + z_1 + " " + z_2 + " of beer.");
          z_1--;
          if (z_1 == 1) {
            z_2 = "bottle";
          }
          if (z_1 == 0) {
            System.out.println("Take one down and pass it around, no more bottles of beer on the wall.");
          } else {
            System.out.println("Take one down and pass it around, " + z_1 + " " + z_2 + " of beer on the wall.");
          }
        }
        System.out.println("No more bottles of beer on the wall, no more bottles of beer.");
        System.out.println("Go to the store and buy some more, 99 bottles of beer on the wall.");
      }
    }