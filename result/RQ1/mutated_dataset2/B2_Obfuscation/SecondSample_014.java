    import java.util.Scanner;

    public class BrainfuckInterpreter {
        public static void main(String[] item_0) {
            Scanner data_1 = new Scanner(System.in);

            String[] bar_2 = item_0;
            for (String val_3 : bar_2) {
                int[] bar_4 = new int[30000];
                int y_5 = 0;
                int val_6 = val_3.length();
                int foo_7 = 0;
                while (foo_7 < val_6) {
                    char data_8 = val_3.charAt(foo_7);
                    switch(data_8) {
                        case '>': y_5++; break;
                        case '<': y_5--; break;
                        case '+': bar_4[y_5]++; break;
                        case '-': bar_4[y_5]--; break;
                        case '.': System.out.print((char) bar_4[y_5]); break;
                        case '[': if (bar_4[y_5] == 0) {
                                        int x_9 = 1;
                                        while (x_9 != 0) {
                                            foo_7++;
                                            char data_10 = val_3.charAt(foo_7);
                                            if (data_10 == '[') x_9++;
                                            else if (data_10 == ']') x_9--;
                                        }
                                   } break;
                        case ']': if (bar_4[y_5] != 0) {
                                        int x_9 = 1;
                                        while (x_9 != 0) {
                                            foo_7--;
                                            char y_11 = val_3.charAt(foo_7);
                                            if (y_11 == ']') x_9++;
                                            else if (y_11 == '[') x_9--;
                                        }
                                   } break;
                    }
                    foo_7++;
                }
            }
        }
    }