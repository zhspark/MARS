    public class LuckyNumbers {
        public static void main(String[] bar_0) {
            int[] data_1 = new int[1000];
            //initialize array with odd numbers
            for (int obj_2 = 0, bar_3 = 1; obj_2 < data_1.length; obj_2++, bar_3 += 2) {
                data_1[obj_2] = bar_3;
            }
            //sieve process
            for (int foo_4 = 2; foo_4 <= 1000; foo_4++) {
                int y_5 = 0;
                for (int obj_2 = 0, bar_6 = 1; obj_2 < data_1.length; obj_2++) {
                    if (bar_6 == foo_4) {
                        bar_6 = 1;
                    } else {
                        data_1[y_5++] = data_1[obj_2];
                        bar_6++;
                    }
                }
            }
            //print first 1000 terms
            for (int obj_2 = 0; obj_2 < data_1.length; obj_2++) {
                System.out.print(data_1[obj_2] + " ");
            }
        }
    }