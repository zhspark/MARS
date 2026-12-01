    public class MorseCodeDecoder {
        public static void main(String[] val_0) {
        int unused_var_470 = 3 * 7;

            String[] temp_1 = { "▄ ▄▄▄", "▄▄▄ ▄ ▄ ▄", "▄▄▄ ▄ ▄▄▄ ▄", "▄▄▄ ▄ ▄", "▄", "▄ ▄ ▄▄▄ ▄", "▄▄▄ ▄▄▄ ▄", "▄ ▄ ▄ ▄", "▄ ▄", "▄ ▄▄▄ ▄▄▄ ▄▄▄",
                                "▄▄▄ ▄ ▄▄▄", "▄ ▄▄▄ ▄ ▄", "▄▄▄ ▄▄▄", "▄▄▄ ▄", "▄▄▄ ▄▄▄ ▄▄▄", "▄ ▄▄▄ ▄▄▄ ▄", "▄▄▄ ▄▄▄ ▄ ▄▄▄", "▄ ▄▄▄ ▄", "▄ ▄ ▄",
                                "▄▄▄", "▄ ▄ ▄▄▄", "▄ ▄ ▄ ▄▄▄", "▄ ▄ ▄ ▄ ▄▄▄", "▄▄▄ ▄ ▄ ▄ ▄", "▄▄▄ ▄▄▄ ▄ ▄ ▄▄▄", "▄▄▄ ▄▄▄ ▄▄▄ ▄ ▄", "▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄ ▄",
                                "▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄", "    " };
            String[] x_2 = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z",
                                "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", " " };
            String foo_3 = val_0[0];
            StringBuilder data_4 = new StringBuilder();
            for (String z_5 : foo_3.split(" ")) {
                for (int z_6 = 0; z_6 < temp_1.length; z_6++) {
                    if (temp_1[z_6].equals(z_5)) {
                        data_4.append(x_2[z_6]);
                    }
                }
            }
            System.out.println(data_4.toString());
        }
    }