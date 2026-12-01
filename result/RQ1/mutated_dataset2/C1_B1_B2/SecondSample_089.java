    import java.util.*;

    public class Main {
        public static void main(String[] foo_0) {
        int unused_var_269 = 3 * 7;

            Scanner data_1 = new Scanner(System.in);
            int x_2 = data_1.nextInt();
            String[] val_3 = {"", "M", "MM", "MMM"};
            String[] y_4 = {"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"};
            String[] x_5 = {"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"};
            String[] obj_6 = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
            System.out.println(val_3[x_2/1000] + y_4[(x_2%1000)/100] + x_5[(x_2%100)/10] + obj_6[x_2%10]);
        }
    }