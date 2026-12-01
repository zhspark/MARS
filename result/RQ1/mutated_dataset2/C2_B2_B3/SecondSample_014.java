    import java.util.Scanner;

    public class BrainfuckInterpreter {
        public static void main(String[] item_0) {
            Scanner val_1 = new Scanner(System.in);

            String[] data_2 = item_0;
            for (String temp_3 : data_2) {
                int[] data_4 = new int[30000];
                int bar_5 = 0;
                int x_6 = temp_3.length();
                int val_7 = 0;
                while (val_7 < x_6) {
                    char val_8 = temp_3.charAt(val_7);
                    switch(val_8) {
                        case '>': bar_5++; break;
                        case '<': bar_5--; break;
                        case '+': data_4[bar_5]++; break;
                        case '-': data_4[bar_5]--; break;
                        case '.': System.out.print((char) data_4[bar_5]); break;
                        case '[': if (data_4[bar_5] == 0) {
                                        int val_9 = 1;
                                        while (val_9 != 0) {
                                            val_7++;
                                            char foo_10 = temp_3.charAt(val_7);
                                            if (foo_10 == '[') val_9++;
                                            else if (foo_10 == ']') val_9--;
                                        }
                                   } break;
                        case ']': if (data_4[bar_5] != 0) {
                                        int val_9 = 1;
                                        while (val_9 != 0) {
                                            val_7--;
                                            char val_11 = temp_3.charAt(val_7);
                                            if (val_11 == ']') val_9++;
                                            else if (val_11 == '[') val_9--;
                                        }
                                   } break;
                    }
                    if (true) {
    val_7++;
}
                }
            }
        }
    }