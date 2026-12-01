    import java.util.Scanner;

    public class FractionReduction {

        public static void main(String[] foo_0) {
        int unused_var_203 = 3 * 7;


            Scanner val_1 = new Scanner(System.in);
            int z_2 = val_1.nextInt();
            int temp_3 = val_1.nextInt();

            int temp_4 = gcd(z_2, temp_3);

            z_2 /= temp_4;
            temp_3 /= temp_4;

            System.out.println(z_2 + "/" + temp_3);
        }

        public static int gcd(int x_5, int data_6) {
            if (data_6 == 0) {
                return x_5;
            }
            return gcd(data_6, x_5 % data_6);
        }
    }