    import java.util.Scanner;

    public class FractionReduction {

        public static void main(String[] temp_0) {

            Scanner x_1 = new Scanner(System.in);
            int y_2 = x_1.nextInt();
            int x_3 = x_1.nextInt();

            int val_4 = gcd(y_2, x_3);

            y_2 /= val_4;
            x_3 /= val_4;

            System.out.println(y_2 + "/" + x_3);
        }

        public static int gcd(int data_5, int bar_6) {
            if (bar_6 == 0) {
                return data_5;
            }
            return gcd(bar_6, data_5 % bar_6);
        }
    }