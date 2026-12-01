    import java.util.HashMap;

    public class MorseCodeConverter {
        public static String decode(String morseCode) {
            HashMap<String, String> morseToAlpha = new HashMap<>();
            morseToAlpha.put("▄ ▄▄▄", "A");
            morseToAlpha.put("▄▄▄ ▄ ▄ ▄", "B");
            morseToAlpha.put("▄▄▄ ▄ ▄▄▄ ▄", "C");
            morseToAlpha.put("▄▄▄ ▄ ▄", "D");
            morseToAlpha.put("▄", "E");
            morseToAlpha.put("▄ ▄ ▄▄▄ ▄", "F");
            morseToAlpha.put("▄▄▄ ▄▄▄ ▄", "G");
            morseToAlpha.put("▄ ▄ ▄ ▄", "H");
            morseToAlpha.put("▄ ▄", "I");
            morseToAlpha.put("▄ ▄▄▄ ▄▄▄ ▄▄▄", "J");
            morseToAlpha.put("▄▄▄ ▄ ▄▄▄", "K");
            morseToAlpha.put("▄ ▄▄▄ ▄ ▄", "L");
            morseToAlpha.put("▄▄▄ ▄▄▄", "M");
            morseToAlpha.put("▄▄▄ ▄", "N");
            morseToAlpha.put("▄▄▄ ▄▄▄ ▄▄▄", "O");
            morseToAlpha.put("▄ ▄▄▄ ▄▄▄ ▄", "P");
            morseToAlpha.put("▄▄▄ ▄▄▄ ▄ ▄▄▄", "Q");
            morseToAlpha.put("▄ ▄▄▄ ▄", "R");
            morseToAlpha.put("▄ ▄ ▄", "S");
            morseToAlpha.put("▄▄▄", "T");
            morseToAlpha.put("▄ ▄ ▄▄▄", "U");
            morseToAlpha.put("▄ ▄ ▄ ▄▄▄", "V");
            morseToAlpha.put("▄ ▄▄▄ ▄▄▄", "W");
            morseToAlpha.put("▄▄▄ ▄ ▄ ▄▄▄", "X");
            morseToAlpha.put("▄▄▄ ▄ ▄▄▄ ▄▄▄", "Y");
            morseToAlpha.put("▄▄▄ ▄▄▄ ▄ ▄", "Z");
            morseToAlpha.put("▄ ▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄", "1");
            morseToAlpha.put("▄ ▄ ▄▄▄ ▄▄▄ ▄▄▄", "2");
            morseToAlpha.put("▄ ▄ ▄ ▄▄▄ ▄▄▄", "3");
            morseToAlpha.put("▄ ▄ ▄ ▄ ▄▄▄", "4");
            morseToAlpha.put("▄ ▄ ▄ ▄ ▄", "5");
            morseToAlpha.put("▄▄▄ ▄ ▄ ▄ ▄", "6");
            morseToAlpha.put("▄▄▄ ▄▄▄ ▄ ▄ ▄", "7");
            morseToAlpha.put("▄▄▄ ▄▄▄ ▄▄▄ ▄ ▄", "8");
            morseToAlpha.put("▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄ ▄", "9");
            morseToAlpha.put("▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄", "0");
            morseToAlpha.put("    ", " ");

            String[] words = morseCode.split("          ");
            StringBuilder result = new StringBuilder();
            for (String word : words) {
                String[] letters = word.split("   ");
                for (String letter : letters) {
                    String[] signals = letter.split(" ");
                    for (String signal : signals) {
                        result.append(morseToAlpha.get(signal));
                    }
                    result.append(" ");
                }
                result.deleteCharAt(result.lastIndexOf(" "));
                result.append(" ");
            }
            result.deleteCharAt(result.lastIndexOf(" "));
            return result.toString();
        }
    }