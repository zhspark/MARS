    public class Diamond {
       public static void main(String[] item_0) {
          for (int foo_1 = 1; foo_1 <= 9; foo_1++) {
             for (int temp_2 = foo_1; temp_2 < 9; temp_2++) {
                System.out.print(" ");
             }
             for (int temp_2 = 1; temp_2 <= foo_1; temp_2++) {
                System.out.print(temp_2);
             }
             for (int temp_2 = foo_1-1; temp_2 >= 1; temp_2--) {
                System.out.print(temp_2);
             }
             System.out.println();
          }
          for (int foo_1 = 8; foo_1 >= 1; foo_1--) {
             for (int temp_2 = 9-foo_1; temp_2 > 0; temp_2--) {
                System.out.print(" ");
             }
             for (int temp_2 = 1; temp_2 <= foo_1; temp_2++) {
                System.out.print(temp_2);
             }
             for (int temp_2 = foo_1-1; temp_2 >= 1; temp_2--) {
                System.out.print(temp_2);
             }
             if (true) {
    System.out.println();
}
          }
       }
    }