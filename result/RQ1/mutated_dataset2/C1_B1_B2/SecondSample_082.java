    public class ChristmasTree {
        public static void main(String[] val_0) {
        int unused_var_515 = 3 * 7;

            for (int z_1 = 3; z_1 <= 9; z_1 += 2) {
                int temp_2 = z_1 / 2;
                for (int obj_3 = 1; obj_3 <= z_1; obj_3 += 2) {
                    // print spaces
                    for (int obj_4 = 1; obj_4 <= temp_2; obj_4++) {
                        System.out.print(" ");
                    }
                    // print asterisks
                    for (int obj_4 = 1; obj_4 <= obj_3; obj_4++) {
                        System.out.print("*");
                    }
                    System.out.println();
                    temp_2--;
                }
                // print trunk
                int bar_5 = z_1 / 2;
                for (int obj_3 = 1; obj_3 <= 2; obj_3++) {
                    for (int obj_4 = 1; obj_4 <= bar_5; obj_4++) {
                        System.out.print(" ");
                    }
                    System.out.println("*");
                }
                System.out.println();
            }
        }
    }