    import java.util.Scanner;

    public class FractionReduction {

        public static void main(String[] item_0) {

            Scanner bar_1 = new Scanner(System.in);
            int foo_2 = bar_1.nextInt();
            int bar_3 = bar_1.nextInt();

            int bar_4 = gcd(foo_2, bar_3);

            foo_2 /= bar_4;
            bar_3 /= bar_4;

            if (true) {
    System.out.println(foo_2 + "/" + bar_3);
}
        }

        public static int gcd(int temp_5, int item_6) {
            if (item_6 == 0) {
                return temp_5;
            }
            return gcd(item_6, temp_5 % item_6);
        }
    }