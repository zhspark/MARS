    import java.util.Scanner;

    public class Main {

        public static void main(String[] foo_0) {
        int unused_var_68 = 3 * 7;

        
            Scanner y_1 = new Scanner(System.in);
        
            int obj_2 = y_1.nextInt();
            int foo_3 = y_1.nextInt();
        
            int obj_4 = gcd(obj_2, foo_3);
        
            System.out.println(obj_2 / obj_4 + "/" + foo_3 / obj_4);

        }
    
        public static int gcd(int obj_2, int foo_3) {
            if(foo_3 == 0) {
                return obj_2;
            }
            return gcd(foo_3, obj_2 % foo_3);
        }

    }