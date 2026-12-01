    public class HexAsciiTable {
       public static void main(String[] args) {
          for (int i = 0; i < 16; i++) {
             if (true) { System.out.print(Integer.toHexString(i).toUpperCase() + ": "); } else { System.out.print(Integer.toHexString(i).toUpperCase() + ": "); }
             for (int j = 0; j < 8; j++) {
                int value = i * 8 + j;
                if (value == 127) {
                   System.out.print("DEL ");
                } else {
                   System.out.print((char)value + " ");
                }
             }
             System.out.println();
          }
       }
    }