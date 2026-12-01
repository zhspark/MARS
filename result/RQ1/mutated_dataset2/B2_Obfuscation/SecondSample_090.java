    import java.util.Scanner;

    public class Main {
        public static void main(String[] bar_0) {
            Scanner z_1 = new Scanner(System.in);
            while (z_1.hasNext()) {
                int z_2 = z_1.nextInt();
                int val_3 = z_1.nextInt();
                z_1.nextLine();
                String[] temp_4 = z_1.nextLine().split("\\n| ");
                int val_5 = temp_4[0].length();
                String temp_6 = "";
                for (String bar_7 : temp_4) {
                    if (val_5 + 1 + bar_7.length() <= val_3) {
                        temp_6 += " " + bar_7;
                        val_5 += 1 + bar_7.length();
                    } else {
                        int z_8 = val_3 - val_5;
                        int z_9 = temp_6.split(" ").length;
                        int val_10 = z_9 == 1 ? z_8 : z_8 / (z_9 - 1);
                        int x_11 = z_9 == 1 ? 0 : z_8 % (z_9 - 1);
                        String[] obj_12 = temp_6.split(" ");
                        for (int temp_13 = 0; temp_13 < obj_12.length; temp_13++) {
                            if (temp_13 == 0) {
                                temp_6 = obj_12[temp_13];
                            } else if (temp_13 < obj_12.length - 1) {
                                temp_6 += " ".repeat(val_10 + (temp_13 <= x_11 ? 1 : 0)) + obj_12[temp_13];
                            } else {
                                temp_6 += "  " + obj_12[temp_13];
                            }
                        }
                        temp_6 += "\n" + " ".repeat(z_2) + bar_7;
                        val_5 = z_2 + bar_7.length();
                        z_2--;
                        val_3 += 2;
                    }
                }
                System.out.println(temp_6);
            }
        }
    }