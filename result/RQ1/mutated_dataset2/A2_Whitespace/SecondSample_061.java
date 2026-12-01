    public class MorseCodeDecoder {   
        public static void main(String[] args) {   
            String[] codes = { "▄ ▄▄▄", "▄▄▄ ▄ ▄ ▄", "▄▄▄ ▄ ▄▄▄ ▄", "▄▄▄ ▄ ▄", "▄", "▄ ▄ ▄▄▄ ▄", "▄▄▄ ▄▄▄ ▄", "▄ ▄ ▄ ▄", "▄ ▄", "▄ ▄▄▄ ▄▄▄ ▄▄▄",   
                                "▄▄▄ ▄ ▄▄▄", "▄ ▄▄▄ ▄ ▄", "▄▄▄ ▄▄▄", "▄▄▄ ▄", "▄▄▄ ▄▄▄ ▄▄▄", "▄ ▄▄▄ ▄▄▄ ▄", "▄▄▄ ▄▄▄ ▄ ▄▄▄", "▄ ▄▄▄ ▄", "▄ ▄ ▄",   
                                "▄▄▄", "▄ ▄ ▄▄▄", "▄ ▄ ▄ ▄▄▄", "▄ ▄ ▄ ▄ ▄▄▄", "▄▄▄ ▄ ▄ ▄ ▄", "▄▄▄ ▄▄▄ ▄ ▄ ▄▄▄", "▄▄▄ ▄▄▄ ▄▄▄ ▄ ▄", "▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄ ▄",   
                                "▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄", "    " };   
            String[] keys = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z",   
                                "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", " " };   
            String message = args[0];   
            StringBuilder result = new StringBuilder();   
            for (String code : message.split(" ")) {   
                for (int i = 0; i < codes.length; i++) {   
                    if (codes[i].equals(code)) {   
                        result.append(keys[i]);   
                    }   
                }   
            }   
            System.out.println(result.toString());   
        }   
    }   


