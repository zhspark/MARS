    import java.util.Scanner;

    public class SevenSegmentDisplay {

        public static void main(String[] item_0) {
            Scanner temp_1 = new Scanner(System.in);
            String data_2 = temp_1.nextLine();
            String[] x_3 = new String[3];

            for (int y_4 = 0; y_4 < data_2.length(); y_4++) {
                int obj_5 = Integer.parseInt(String.valueOf(data_2.charAt(y_4)));

                switch (obj_5) {
                    case 0:
                        x_3[0] += " _ ";
                        x_3[1] += "| |";
                        x_3[2] += "|_|";
                        break;
                    case 1:
                        x_3[0] += "   ";
                        x_3[1] += "  |";
                        x_3[2] += "  |";
                        break;
                    case 2:
                        x_3[0] += " _ ";
                        x_3[1] += " _|";
                        x_3[2] += "|_ ";
                        break;
                    case 3:
                        x_3[0] += " _ ";
                        x_3[1] += " _|";
                        x_3[2] += " _|";
                        break;
                    case 4:
                        x_3[0] += "   ";
                        x_3[1] += "|_|";
                        x_3[2] += "  |";
                        break;
                    case 5:
                        x_3[0] += " _ ";
                        x_3[1] += "|_ ";
                        x_3[2] += " _|";
                        break;
                    case 6:
                        x_3[0] += " _ ";
                        x_3[1] += "|_ ";
                        x_3[2] += "|_|";
                        break;
                    case 7:
                        x_3[0] += " _ ";
                        x_3[1] += "  |";
                        x_3[2] += "  |";
                        break;
                    case 8:
                        x_3[0] += " _ ";
                        x_3[1] += "|_|";
                        x_3[2] += "|_|";
                        break;
                    case 9:
                        x_3[0] += " _ ";
                        x_3[1] += "|_|";
                        x_3[2] += " _|";
                        break;
                }
            }

            System.out.println(x_3[0]);
            System.out.println(x_3[1]);
            System.out.println(x_3[2]);
        }

    }