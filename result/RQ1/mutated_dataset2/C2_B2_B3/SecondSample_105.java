    public class HexAsciiTable {
       public static void main(String[] data_0) {
          for (int bar_1 = 0; bar_1 < 16; bar_1++) {
             if (true) {
    System.out.print(Integer.toHexString(bar_1).toUpperCase() + ": ");
}
             for (int z_2 = 0; z_2 < 8; z_2++) {
                int foo_3 = bar_1 * 8 + z_2;
                if (foo_3 == 127) {
                   System.out.print("DEL ");
                } else {
                   System.out.print((char)foo_3 + " ");
                }
             }
             System.out.println();
          }
       }
    }