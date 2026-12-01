    public class Main {
      public static void main(String[] item_0) {
        int bar_1 = 99;
        String item_2 = "bottles";
        while (bar_1 > 0) {
          if (bar_1 == 1) {
            item_2 = "bottle";
          }
          System.out.println(bar_1 + " " + item_2 + " of beer on the wall, " + bar_1 + " " + item_2 + " of beer.");
          bar_1--;
          if (bar_1 == 1) {
            item_2 = "bottle";
          }
          if (bar_1 == 0) {
            System.out.println("Take one down and pass it around, no more bottles of beer on the wall.");
          } else {
            System.out.println("Take one down and pass it around, " + bar_1 + " " + item_2 + " of beer on the wall.");
          }
        }
        System.out.println("No more bottles of beer on the wall, no more bottles of beer.");
        System.out.println("Go to the store and buy some more, 99 bottles of beer on the wall.");
      }
    }