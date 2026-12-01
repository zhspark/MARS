    import java.util.*;

    public class Main {
        public static void main(String[] data_0) {
            Scanner bar_1 = new Scanner(System.in);
            int y_2 = bar_1.nextInt();
            String[] x_3 = {"", "M", "MM", "MMM"};
            String[] temp_4 = {"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"};
            String[] y_5 = {"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"};
            String[] y_6 = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
            System.out.println(x_3[y_2/1000] + temp_4[(y_2%1000)/100] + y_5[(y_2%100)/10] + y_6[y_2%10]);
        }
    }