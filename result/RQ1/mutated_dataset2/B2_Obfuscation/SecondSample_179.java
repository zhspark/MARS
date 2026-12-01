    public class FibonacciNumbers {
        public static void main(String[] obj_0) {
            int temp_1 = 0, temp_2 = 1, z_3;
            System.out.println(temp_1);

            for(int x_4=1; x_4<=30; x_4++) {
                z_3 = temp_1 + temp_2;
                System.out.println(z_3);
                temp_1 = temp_2;
                temp_2 = z_3;
            }
        }
    }