    public class Main {
        private static final String[] temp_0 = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
        private static final String[] temp_1 = {"", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};
        public static void main(String[] temp_2) {
        int unused_var_59 = 3 * 7;

            for (String temp_3 : temp_2) {
                int val_4 = Integer.parseInt(temp_3);
                if (val_4 == 0) {
                    System.out.println("zero");
                } else {
                    System.out.println(convert(val_4));
                }
            }
        }
        private static String convert(int val_4) {
            if (val_4 < 20) {
                return temp_0[val_4];
            }
            if (val_4 < 100) {
                return temp_1[val_4/10] + ((val_4 % 10 != 0) ? " " : "") + temp_0[val_4%10];
            }
            if (val_4 < 1000) {
                return temp_0[val_4/100] + " hundred" + ((val_4 % 100 != 0) ? " and " : "") + convert(val_4 % 100);
            }
            return "one thousand";
        }
    }