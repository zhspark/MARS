    import java.util.Scanner;

    public class SevenSegmentDisplay {

        public static void main(String[] z_0) {
            Scanner y_1 = new Scanner(System.in);
            String obj_2 = y_1.nextLine();
            String[] obj_3 = new String[3];

            for (int foo_4 = 0; foo_4 < obj_2.length(); foo_4++) {
                int item_5 = Integer.parseInt(String.valueOf(obj_2.charAt(foo_4)));

                switch (item_5) {
                    case 0:
                        obj_3[0] += " _ ";
                        obj_3[1] += "| |";
                        obj_3[2] += "|_|";
                        break;
                    case 1:
                        obj_3[0] += "   ";
                        obj_3[1] += "  |";
                        obj_3[2] += "  |";
                        break;
                    case 2:
                        obj_3[0] += " _ ";
                        obj_3[1] += " _|";
                        obj_3[2] += "|_ ";
                        break;
                    case 3:
                        obj_3[0] += " _ ";
                        obj_3[1] += " _|";
                        obj_3[2] += " _|";
                        break;
                    case 4:
                        obj_3[0] += "   ";
                        obj_3[1] += "|_|";
                        obj_3[2] += "  |";
                        break;
                    case 5:
                        obj_3[0] += " _ ";
                        obj_3[1] += "|_ ";
                        obj_3[2] += " _|";
                        break;
                    case 6:
                        obj_3[0] += " _ ";
                        obj_3[1] += "|_ ";
                        obj_3[2] += "|_|";
                        break;
                    case 7:
                        obj_3[0] += " _ ";
                        obj_3[1] += "  |";
                        obj_3[2] += "  |";
                        break;
                    case 8:
                        obj_3[0] += " _ ";
                        obj_3[1] += "|_|";
                        obj_3[2] += "|_|";
                        break;
                    case 9:
                        obj_3[0] += " _ ";
                        obj_3[1] += "|_|";
                        obj_3[2] += " _|";
                        break;
                }
            }

            if (true) {
    System.out.println(obj_3[0]);
}
            System.out.println(obj_3[1]);
            System.out.println(obj_3[2]);
        }

    }