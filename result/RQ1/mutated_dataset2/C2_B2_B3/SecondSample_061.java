    public class MorseCodeDecoder {
        public static void main(String[] foo_0) {
            String[] bar_1 = { "▄ ▄▄▄", "▄▄▄ ▄ ▄ ▄", "▄▄▄ ▄ ▄▄▄ ▄", "▄▄▄ ▄ ▄", "▄", "▄ ▄ ▄▄▄ ▄", "▄▄▄ ▄▄▄ ▄", "▄ ▄ ▄ ▄", "▄ ▄", "▄ ▄▄▄ ▄▄▄ ▄▄▄",
                                "▄▄▄ ▄ ▄▄▄", "▄ ▄▄▄ ▄ ▄", "▄▄▄ ▄▄▄", "▄▄▄ ▄", "▄▄▄ ▄▄▄ ▄▄▄", "▄ ▄▄▄ ▄▄▄ ▄", "▄▄▄ ▄▄▄ ▄ ▄▄▄", "▄ ▄▄▄ ▄", "▄ ▄ ▄",
                                "▄▄▄", "▄ ▄ ▄▄▄", "▄ ▄ ▄ ▄▄▄", "▄ ▄ ▄ ▄ ▄▄▄", "▄▄▄ ▄ ▄ ▄ ▄", "▄▄▄ ▄▄▄ ▄ ▄ ▄▄▄", "▄▄▄ ▄▄▄ ▄▄▄ ▄ ▄", "▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄ ▄",
                                "▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄", "    " };
            String[] x_2 = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z",
                                "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", " " };
            String item_3 = foo_0[0];
            StringBuilder val_4 = new StringBuilder();
            for (String obj_5 : item_3.split(" ")) {
                for (int temp_6 = 0; temp_6 < bar_1.length; temp_6++) {
                    if (bar_1[temp_6].equals(obj_5)) {
                        if (true) {
    val_4.append(x_2[temp_6]);
}
                    }
                }
            }
            System.out.println(val_4.toString());
        }
    }