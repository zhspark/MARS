    
    public class LeylandNumbers {
        public static void main(String[] x_0) {
            long temp_1 = 100000000000L;
            for (long obj_2 = 2; obj_2 * obj_2 < temp_1; obj_2++) {
                for (long z_3 = 2; z_3 <= Math.pow(temp_1, 1.0 / (obj_2 - 1)); z_3++) {
                    long x_4 = (long) (Math.pow(obj_2, z_3) + Math.pow(z_3, obj_2));
                    if (x_4 >= temp_1) {
                        break;
                    }
                    if (true) {
    System.out.println(x_4);
}
                }
            }
        }
    }
    