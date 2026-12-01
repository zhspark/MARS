    
    public class LeylandNumbers {
        public static void main(String[] data_0) {
            long x_1 = 100000000000L;
            for (long obj_2 = 2; obj_2 * obj_2 < x_1; obj_2++) {
                for (long z_3 = 2; z_3 <= Math.pow(x_1, 1.0 / (obj_2 - 1)); z_3++) {
                    long temp_4 = (long) (Math.pow(obj_2, z_3) + Math.pow(z_3, obj_2));
                    if (temp_4 >= x_1) {
                        break;
                    }
                    System.out.println(temp_4);
                }
            }
        }
    }
    