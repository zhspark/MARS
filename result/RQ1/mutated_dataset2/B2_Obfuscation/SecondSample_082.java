    public class ChristmasTree {
        public static void main(String[] val_0) {
            for (int z_1 = 3; z_1 <= 9; z_1 += 2) {
                int data_2 = z_1 / 2;
                for (int temp_3 = 1; temp_3 <= z_1; temp_3 += 2) {
                    // print spaces
                    for (int data_4 = 1; data_4 <= data_2; data_4++) {
                        System.out.print(" ");
                    }
                    // print asterisks
                    for (int data_4 = 1; data_4 <= temp_3; data_4++) {
                        System.out.print("*");
                    }
                    System.out.println();
                    data_2--;
                }
                // print trunk
                int obj_5 = z_1 / 2;
                for (int temp_3 = 1; temp_3 <= 2; temp_3++) {
                    for (int data_4 = 1; data_4 <= obj_5; data_4++) {
                        System.out.print(" ");
                    }
                    System.out.println("*");
                }
                System.out.println();
            }
        }
    }