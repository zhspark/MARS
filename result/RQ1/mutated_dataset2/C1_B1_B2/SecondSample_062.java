    import java.util.Scanner;

    public class SevenSegmentDisplay {

        public static void main(String[] z_0) {
        int unused_var_47 = 3 * 7;

            Scanner temp_1 = new Scanner(System.in);
            String x_2 = temp_1.nextLine();
            String[] temp_3 = new String[3];

            for (int obj_4 = 0; obj_4 < x_2.length(); obj_4++) {
                int foo_5 = Integer.parseInt(String.valueOf(x_2.charAt(obj_4)));

                switch (foo_5) {
                    case 0:
                        temp_3[0] += " _ ";
                        temp_3[1] += "| |";
                        temp_3[2] += "|_|";
                        break;
                    case 1:
                        temp_3[0] += "   ";
                        temp_3[1] += "  |";
                        temp_3[2] += "  |";
                        break;
                    case 2:
                        temp_3[0] += " _ ";
                        temp_3[1] += " _|";
                        temp_3[2] += "|_ ";
                        break;
                    case 3:
                        temp_3[0] += " _ ";
                        temp_3[1] += " _|";
                        temp_3[2] += " _|";
                        break;
                    case 4:
                        temp_3[0] += "   ";
                        temp_3[1] += "|_|";
                        temp_3[2] += "  |";
                        break;
                    case 5:
                        temp_3[0] += " _ ";
                        temp_3[1] += "|_ ";
                        temp_3[2] += " _|";
                        break;
                    case 6:
                        temp_3[0] += " _ ";
                        temp_3[1] += "|_ ";
                        temp_3[2] += "|_|";
                        break;
                    case 7:
                        temp_3[0] += " _ ";
                        temp_3[1] += "  |";
                        temp_3[2] += "  |";
                        break;
                    case 8:
                        temp_3[0] += " _ ";
                        temp_3[1] += "|_|";
                        temp_3[2] += "|_|";
                        break;
                    case 9:
                        temp_3[0] += " _ ";
                        temp_3[1] += "|_|";
                        temp_3[2] += " _|";
                        break;
                }
            }

            System.out.println(temp_3[0]);
            System.out.println(temp_3[1]);
            System.out.println(temp_3[2]);
        }

    }