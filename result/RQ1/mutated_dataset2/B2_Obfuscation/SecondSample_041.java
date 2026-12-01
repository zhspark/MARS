    public class HexASCIITable {
       public static void main(String[] val_0) {
          for (int bar_1 = 0; bar_1 < 16; bar_1++) {
             System.out.print(Integer.toHexString(bar_1).toUpperCase() + ": ");
             for (int item_2 = 0; item_2 < 8; item_2++) {
                int x_3 = bar_1 * 8 + item_2;
                if (x_3 > 127) {
                   System.out.print("DEL ");
                } else {
                   System.out.print((char)x_3 + " ");
                }
             }
             System.out.println();
          }
       }
    }