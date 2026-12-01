    public class HexAsciiTable {
       public static void main(String[] y_0) {
          for (int val_1 = 0; val_1 < 16; val_1++) {
             System.out.print(Integer.toHexString(val_1).toUpperCase() + ": ");
             for (int val_2 = 0; val_2 < 8; val_2++) {
                int item_3 = val_1 * 8 + val_2;
                if (item_3 == 127) {
                   System.out.print("DEL ");
                } else {
                   System.out.print((char)item_3 + " ");
                }
             }
             System.out.println();
          }
       }
    }