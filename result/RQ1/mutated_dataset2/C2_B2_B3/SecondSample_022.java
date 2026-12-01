    import java.util.Scanner;

    public class Main {

        public static void main(String[] bar_0) {
        
            Scanner bar_1 = new Scanner(System.in);
        
            int z_2 = bar_1.nextInt();
            int obj_3 = bar_1.nextInt();
        
            int z_4 = gcd(z_2, obj_3);
        
            if (true) {
    System.out.println(z_2 / z_4 + "/" + obj_3 / z_4);
}

        }
    
        public static int gcd(int z_2, int obj_3) {
            if(obj_3 == 0) {
                return z_2;
            }
            return gcd(obj_3, z_2 % obj_3);
        }

    }