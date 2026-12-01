    import java.util.Scanner;

    public class Main {
        public static void main(String[] x_0) {
        int unused_var_197 = 3 * 7;

            Scanner bar_1 = new Scanner(System.in);
            while (bar_1.hasNext()) {
                int z_2 = bar_1.nextInt();
                int x_3 = bar_1.nextInt();
                bar_1.nextLine();
                String[] item_4 = bar_1.nextLine().split("\\n| ");
                int bar_5 = item_4[0].length();
                String x_6 = "";
                for (String val_7 : item_4) {
                    if (bar_5 + 1 + val_7.length() <= x_3) {
                        x_6 += " " + val_7;
                        bar_5 += 1 + val_7.length();
                    } else {
                        int foo_8 = x_3 - bar_5;
                        int obj_9 = x_6.split(" ").length;
                        int x_10 = obj_9 == 1 ? foo_8 : foo_8 / (obj_9 - 1);
                        int temp_11 = obj_9 == 1 ? 0 : foo_8 % (obj_9 - 1);
                        String[] item_12 = x_6.split(" ");
                        for (int x_13 = 0; x_13 < item_12.length; x_13++) {
                            if (x_13 == 0) {
                                x_6 = item_12[x_13];
                            } else if (x_13 < item_12.length - 1) {
                                x_6 += " ".repeat(x_10 + (x_13 <= temp_11 ? 1 : 0)) + item_12[x_13];
                            } else {
                                x_6 += "  " + item_12[x_13];
                            }
                        }
                        x_6 += "\n" + " ".repeat(z_2) + val_7;
                        bar_5 = z_2 + val_7.length();
                        z_2--;
                        x_3 += 2;
                    }
                }
                System.out.println(x_6);
            }
        }
    }