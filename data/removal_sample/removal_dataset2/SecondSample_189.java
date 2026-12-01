    public class MorseDecoder {
      public static void main(String[] args) {
        String morseCode = args[0];
        String[] morseLetters = morseCode.split(" ");
    
        StringBuilder result = new StringBuilder();
        for (String morseLetter : morseLetters) {
          switch (morseLetter) {
            case "":
              result.append(" ");
              break;
            case "▄":
              result.append("E");
              break;
            case "▄ ▄":
              result.append("I");
              break;
            case "▄ ▄▄▄":
              result.append("U");
              break;
            case "▄▄":
              result.append("A");
              break;
            case "▄▄ ▄":
              result.append("R");
              break;
            case "▄ ▄ ▄":
              result.append("S");
              break;
            case "▄▄▄":
              result.append("O");
              break;
            case "▄▄▄ ▄":
              result.append("G");
              break;
            case "▄▄▄ ▄ ▄":
              result.append("W");
              break;
            case "▄ ▄▄▄":
              result.append("H");
              break;
            case "▄ ▄▄▄ ▄▄":
              result.append("V");
              break;
            case "▄ ▄ ▄▄▄":
              result.append("F");
              break;
            case "▄▄▄ ▄ ▄ ▄":
              result.append("L");
              break;
            case "▄ ▄▄▄ ▄":
              result.append("P");
              break;
            case "▄▄▄ ▄ ▄▄▄":
              result.append("J");
              break;
            case "▄▄▄ ▄▄▄ ▄":
              result.append("B");
              break;
            case "▄ ▄▄▄ ▄ ▄":
              result.append("X");
              break;
            case "▄ ▄ ▄▄▄ ▄":
              result.append("C");
              break;
            case "▄▄▄ ▄ ▄▄▄ ▄":
              result.append("Y");
              break;
            case "▄ ▄ ▄ ▄▄▄":
              result.append("Z");
              break;
            case "▄ ▄▄▄ ▄▄▄":
              result.append("Q");
              break;
            case "▄▄▄ ▄ ▄▄▄ ▄▄▄":
              result.append("9");
              break;
            case "▄▄▄ ▄▄▄ ▄ ▄▄▄":
              result.append("8");
              break;
            case "▄▄▄ ▄▄▄ ▄▄▄ ▄":
              result.append("0");
              break;
            case "▄ ▄▄▄ ▄▄▄ ▄▄▄":
              result.append("1");
              break;
            case "▄ ▄ ▄▄▄ ▄▄▄ ▄":
              result.append("2");
              break;
            case "▄ ▄ ▄ ▄▄▄ ▄":
              result.append("3");
              break;
            case "▄ ▄ ▄ ▄ ▄▄▄":
              result.append("4");
              break;
            case "▄ ▄ ▄ ▄ ▄":
              result.append("5");
              break;
            case "▄▄▄ ▄ ▄ ▄ ▄":
              result.append("6");
              break;
            case "▄▄▄ ▄▄▄ ▄ ▄ ▄":
              result.append("7");
              break;
            case "         ":
              result.append(" ");
              break;
            default:
              result.append("#");
              break;
          }
        }
    
        System.out.println(result.toString());
      }
    }