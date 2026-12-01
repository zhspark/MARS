    import java.util.Scanner;

    public class Main {

        public static void main(String[] bar_0) {
        
            Scanner obj_1 = new Scanner(System.in);
        
            int obj_2 = obj_1.nextInt();
            int bar_3 = obj_1.nextInt();
        
            int data_4 = gcd(obj_2, bar_3);
        
            System.out.println(obj_2 / data_4 + "/" + bar_3 / data_4);

        }
    
        public static int gcd(int obj_2, int bar_3) {
            if(bar_3 == 0) {
                return obj_2;
            }
            return gcd(bar_3, obj_2 % bar_3);
        }

    }