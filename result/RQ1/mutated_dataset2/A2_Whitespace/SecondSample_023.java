    public class Main {   
        private static final String[] ones = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};   
        private static final String[] tens = {"", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};   
        public static void main(String[] args) {   
            for (String arg : args) {   
                int num = Integer.parseInt(arg);   
                if (num == 0) {   
                    System.out.println("zero");   
                } else {   
                    System.out.println(convert(num));   
                }   
            }   
        }   
        private static String convert(int num) {   
            if (num < 20) {   
                return ones[num];   
            }   
            if (num < 100) {   
                return tens[num/10] + ((num % 10 != 0) ? " " : "") + ones[num%10];   
            }   
            if (num < 1000) {   
                return ones[num/100] + " hundred" + ((num % 100 != 0) ? " and " : "") + convert(num % 100);   
            }   
            return "one thousand";   
        }   
    }   


