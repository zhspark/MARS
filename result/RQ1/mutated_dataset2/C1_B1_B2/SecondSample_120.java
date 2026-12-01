    public class LuckyNumbers {
        public static void main(String[] foo_0) {
        int unused_var_245 = 3 * 7;

            int[] y_1 = new int[1000];
            //initialize array with odd numbers
            for (int bar_2 = 0, val_3 = 1; bar_2 < y_1.length; bar_2++, val_3 += 2) {
                y_1[bar_2] = val_3;
            }
            //sieve process
            for (int foo_4 = 2; foo_4 <= 1000; foo_4++) {
                int item_5 = 0;
                for (int bar_2 = 0, bar_6 = 1; bar_2 < y_1.length; bar_2++) {
                    if (bar_6 == foo_4) {
                        bar_6 = 1;
                    } else {
                        y_1[item_5++] = y_1[bar_2];
                        bar_6++;
                    }
                }
            }
            //print first 1000 terms
            for (int bar_2 = 0; bar_2 < y_1.length; bar_2++) {
                System.out.print(y_1[bar_2] + " ");
            }
        }
    }