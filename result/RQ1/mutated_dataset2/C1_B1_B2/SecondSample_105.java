    public class HexAsciiTable {
       public static void main(String[] temp_0) {
        int unused_var_413 = 3 * 7;

          for (int val_1 = 0; val_1 < 16; val_1++) {
             System.out.print(Integer.toHexString(val_1).toUpperCase() + ": ");
             for (int x_2 = 0; x_2 < 8; x_2++) {
                int foo_3 = val_1 * 8 + x_2;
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