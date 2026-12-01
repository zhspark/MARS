    public class ChristmasTree {
        public static void main(String[] y_0) {
            for (int x_1 = 3; x_1 <= 9; x_1 += 2) {
                int obj_2 = x_1 / 2;
                for (int x_3 = 1; x_3 <= x_1; x_3 += 2) {
                    // print spaces
                    for (int bar_4 = 1; bar_4 <= obj_2; bar_4++) {
                        if (true) {
    System.out.print(" ");
}
                    }
                    // print asterisks
                    for (int bar_4 = 1; bar_4 <= x_3; bar_4++) {
                        System.out.print("*");
                    }
                    System.out.println();
                    obj_2--;
                }
                // print trunk
                int obj_5 = x_1 / 2;
                for (int x_3 = 1; x_3 <= 2; x_3++) {
                    for (int bar_4 = 1; bar_4 <= obj_5; bar_4++) {
                        System.out.print(" ");
                    }
                    System.out.println("*");
                }
                System.out.println();
            }
        }
    }