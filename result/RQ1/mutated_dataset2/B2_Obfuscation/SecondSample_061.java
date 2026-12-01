    public class MorseCodeDecoder {
        public static void main(String[] item_0) {
            String[] foo_1 = { "▄ ▄▄▄", "▄▄▄ ▄ ▄ ▄", "▄▄▄ ▄ ▄▄▄ ▄", "▄▄▄ ▄ ▄", "▄", "▄ ▄ ▄▄▄ ▄", "▄▄▄ ▄▄▄ ▄", "▄ ▄ ▄ ▄", "▄ ▄", "▄ ▄▄▄ ▄▄▄ ▄▄▄",
                                "▄▄▄ ▄ ▄▄▄", "▄ ▄▄▄ ▄ ▄", "▄▄▄ ▄▄▄", "▄▄▄ ▄", "▄▄▄ ▄▄▄ ▄▄▄", "▄ ▄▄▄ ▄▄▄ ▄", "▄▄▄ ▄▄▄ ▄ ▄▄▄", "▄ ▄▄▄ ▄", "▄ ▄ ▄",
                                "▄▄▄", "▄ ▄ ▄▄▄", "▄ ▄ ▄ ▄▄▄", "▄ ▄ ▄ ▄ ▄▄▄", "▄▄▄ ▄ ▄ ▄ ▄", "▄▄▄ ▄▄▄ ▄ ▄ ▄▄▄", "▄▄▄ ▄▄▄ ▄▄▄ ▄ ▄", "▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄ ▄",
                                "▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄", "    " };
            String[] bar_2 = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z",
                                "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", " " };
            String obj_3 = item_0[0];
            StringBuilder x_4 = new StringBuilder();
            for (String foo_5 : obj_3.split(" ")) {
                for (int x_6 = 0; x_6 < foo_1.length; x_6++) {
                    if (foo_1[x_6].equals(foo_5)) {
                        x_4.append(bar_2[x_6]);
                    }
                }
            }
            System.out.println(x_4.toString());
        }
    }