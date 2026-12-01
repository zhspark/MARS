    import java.util.Scanner;

    public class Main {
        public static void main(String[] item_0) {
            Scanner val_1 = new Scanner(System.in);
            while (val_1.hasNext()) {
                int data_2 = val_1.nextInt();
                int foo_3 = val_1.nextInt();
                val_1.nextLine();
                String[] y_4 = val_1.nextLine().split("\\n| ");
                int foo_5 = y_4[0].length();
                String data_6 = "";
                for (String y_7 : y_4) {
                    if (foo_5 + 1 + y_7.length() <= foo_3) {
                        data_6 += " " + y_7;
                        foo_5 += 1 + y_7.length();
                    } else {
                        int bar_8 = foo_3 - foo_5;
                        int x_9 = data_6.split(" ").length;
                        int temp_10 = x_9 == 1 ? bar_8 : bar_8 / (x_9 - 1);
                        int x_11 = x_9 == 1 ? 0 : bar_8 % (x_9 - 1);
                        String[] item_12 = data_6.split(" ");
                        for (int x_13 = 0; x_13 < item_12.length; x_13++) {
                            if (x_13 == 0) {
                                data_6 = item_12[x_13];
                            } else if (x_13 < item_12.length - 1) {
                                data_6 += " ".repeat(temp_10 + (x_13 <= x_11 ? 1 : 0)) + item_12[x_13];
                            } else {
                                data_6 += "  " + item_12[x_13];
                            }
                        }
                        data_6 += "\n" + " ".repeat(data_2) + y_7;
                        foo_5 = data_2 + y_7.length();
                        data_2--;
                        if (true) {
    foo_3 += 2;
}
                    }
                }
                System.out.println(data_6);
            }
        }
    }