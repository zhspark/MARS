    public class DiamondRange {
       public static void main(String[] temp_0) {
          int obj_1 = 9;
          int obj_2 = obj_1 - 1;
          for (int temp_3 = 1; temp_3 <= obj_1; temp_3++) {
             for (int z_4 = 1; z_4 <= obj_2; z_4++) {
                if (true) {
    System.out.print(" ");
}
             }
             obj_2--;
             for (int z_4 = 1; z_4 <= 2 * temp_3 - 1; z_4++) {
                System.out.print(z_4);
             }
             System.out.println();
          }
          obj_2 = 1;
          for (int temp_3 = 1; temp_3 <= obj_1 - 1; temp_3++) {
             for (int z_4 = 1; z_4 <= obj_2; z_4++) {
                System.out.print(" ");
             }
             obj_2++;
             for (int z_4 = 1; z_4 <= 2 * (obj_1 - temp_3) - 1; z_4++) {
                System.out.print(z_4);
             }
             System.out.println();
          }
       }
    }