    public class Main {
        private static final String[] bar_0 = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
        private static final String[] bar_1 = {"", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};
        public static void main(String[] data_2) {
            for (String foo_3 : data_2) {
                int x_4 = Integer.parseInt(foo_3);
                if (x_4 == 0) {
                    System.out.println("zero");
                } else {
                    System.out.println(convert(x_4));
                }
            }
        }
        private static String convert(int x_4) {
            if (x_4 < 20) {
                return bar_0[x_4];
            }
            if (x_4 < 100) {
                return bar_1[x_4/10] + ((x_4 % 10 != 0) ? " " : "") + bar_0[x_4%10];
            }
            if (x_4 < 1000) {
                return bar_0[x_4/100] + " hundred" + ((x_4 % 100 != 0) ? " and " : "") + convert(x_4 % 100);
            }
            return "one thousand";
        }
    }