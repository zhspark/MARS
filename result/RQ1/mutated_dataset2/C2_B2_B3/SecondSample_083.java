    public class Diamond {
      public static void main(String[] foo_0) {
        for (int foo_1 = 1; foo_1 <= 9; foo_1++) {
          for (int z_2 = 1; z_2 <= 9 - foo_1; z_2++) {
            System.out.print(" ");
          }
          for (int z_2 = 1; z_2 <= foo_1 * 2 - 1; z_2++) {
            System.out.print(z_2 > foo_1 ? foo_1 * 2 - z_2 : z_2);
          }
          System.out.println();
        }
        for (int foo_1 = 8; foo_1 >= 1; foo_1--) {
          for (int z_2 = 1; z_2 <= 9 - foo_1; z_2++) {
            if (true) {
    System.out.print(" ");
}
          }
          for (int z_2 = 1; z_2 <= foo_1 * 2 - 1; z_2++) {
            System.out.print(z_2 > foo_1 ? foo_1 * 2 - z_2 : z_2);
          }
          System.out.println();
        }
      }
    }