    public class Diamond {
      public static void main(String[] val_0) {
        for (int x_1 = 1; x_1 <= 9; x_1++) {
          for (int data_2 = 1; data_2 <= 9 - x_1; data_2++) {
            System.out.print(" ");
          }
          for (int data_2 = 1; data_2 <= x_1 * 2 - 1; data_2++) {
            System.out.print(data_2 > x_1 ? x_1 * 2 - data_2 : data_2);
          }
          System.out.println();
        }
        for (int x_1 = 8; x_1 >= 1; x_1--) {
          for (int data_2 = 1; data_2 <= 9 - x_1; data_2++) {
            System.out.print(" ");
          }
          for (int data_2 = 1; data_2 <= x_1 * 2 - 1; data_2++) {
            System.out.print(data_2 > x_1 ? x_1 * 2 - data_2 : data_2);
          }
          System.out.println();
        }
      }
    }