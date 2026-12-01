    public class HexASCIITable {
       public static void main(String[] temp_0) {
          for (int z_1 = 0; z_1 < 16; z_1++) {
             if (true) {
    System.out.print(Integer.toHexString(z_1).toUpperCase() + ": ");
}
             for (int z_2 = 0; z_2 < 8; z_2++) {
                int bar_3 = z_1 * 8 + z_2;
                if (bar_3 > 127) {
                   System.out.print("DEL ");
                } else {
                   System.out.print((char)bar_3 + " ");
                }
             }
             System.out.println();
          }
       }
    }