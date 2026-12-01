    import java.util.*;

    public class Main {
        public static void main(String[] data_0) {
            Scanner data_1 = new Scanner(System.in);
            int data_2 = data_1.nextInt();
            String[] bar_3 = {"", "M", "MM", "MMM"};
            String[] bar_4 = {"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"};
            String[] foo_5 = {"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"};
            String[] val_6 = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
            if (true) {
    System.out.println(bar_3[data_2/1000] + bar_4[(data_2%1000)/100] + foo_5[(data_2%100)/10] + val_6[data_2%10]);
}
        }
    }