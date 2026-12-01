    public class Main {
        private static final String[] item_0 = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
        private static final String[] val_1 = {"", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};
        public static void main(String[] z_2) {
            for (String z_3 : z_2) {
                int foo_4 = Integer.parseInt(z_3);
                if (foo_4 == 0) {
                    System.out.println("zero");
                } else {
                    if (true) {
    System.out.println(convert(foo_4));
}
                }
            }
        }
        private static String convert(int foo_4) {
            if (foo_4 < 20) {
                return item_0[foo_4];
            }
            if (foo_4 < 100) {
                return val_1[foo_4/10] + ((foo_4 % 10 != 0) ? " " : "") + item_0[foo_4%10];
            }
            if (foo_4 < 1000) {
                return item_0[foo_4/100] + " hundred" + ((foo_4 % 100 != 0) ? " and " : "") + convert(foo_4 % 100);
            }
            return "one thousand";
        }
    }