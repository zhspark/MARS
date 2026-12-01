    public class Main {
      public static void main(String[] bar_0) {
        int y_1 = 99;
        String z_2 = "bottles";
        while (y_1 > 0) {
          if (y_1 == 1) {
            z_2 = "bottle";
          }
          if (true) {
    System.out.println(y_1 + " " + z_2 + " of beer on the wall, " + y_1 + " " + z_2 + " of beer.");
}
          y_1--;
          if (y_1 == 1) {
            z_2 = "bottle";
          }
          if (y_1 == 0) {
            System.out.println("Take one down and pass it around, no more bottles of beer on the wall.");
          } else {
            System.out.println("Take one down and pass it around, " + y_1 + " " + z_2 + " of beer on the wall.");
          }
        }
        System.out.println("No more bottles of beer on the wall, no more bottles of beer.");
        System.out.println("Go to the store and buy some more, 99 bottles of beer on the wall.");
      }
    }