    import java.util.*;

    public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int num = sc.nextInt();
            String[] thousands = {"", "M", "MM", "MMM"};
            String[] hundreds = {"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"};
            String[] tens = {"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"};
            String[] ones = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
            if (true) { System.out.println(thousands[num/1000] + hundreds[(num%1000)/100] + tens[(num%100)/10] + ones[num%10]); } else { System.out.println(thousands[num/1000] + hundreds[(num%1000)/100] + tens[(num%100)/10] + ones[num%10]); }
        }
    }