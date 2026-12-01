    import java.util.Scanner;

    public class BrainfuckInterpreter {
        public static void main(String[] temp_0) {
        int unused_var_119 = 3 * 7;

            Scanner x_1 = new Scanner(System.in);

            String[] z_2 = temp_0;
            for (String obj_3 : z_2) {
                int[] x_4 = new int[30000];
                int x_5 = 0;
                int obj_6 = obj_3.length();
                int data_7 = 0;
                while (data_7 < obj_6) {
                    char bar_8 = obj_3.charAt(data_7);
                    switch(bar_8) {
                        case '>': x_5++; break;
                        case '<': x_5--; break;
                        case '+': x_4[x_5]++; break;
                        case '-': x_4[x_5]--; break;
                        case '.': System.out.print((char) x_4[x_5]); break;
                        case '[': if (x_4[x_5] == 0) {
                                        int item_9 = 1;
                                        while (item_9 != 0) {
                                            data_7++;
                                            char y_10 = obj_3.charAt(data_7);
                                            if (y_10 == '[') item_9++;
                                            else if (y_10 == ']') item_9--;
                                        }
                                   } break;
                        case ']': if (x_4[x_5] != 0) {
                                        int item_9 = 1;
                                        while (item_9 != 0) {
                                            data_7--;
                                            char y_11 = obj_3.charAt(data_7);
                                            if (y_11 == ']') item_9++;
                                            else if (y_11 == '[') item_9--;
                                        }
                                   } break;
                    }
                    data_7++;
                }
            }
        }
    }