    public class HexASCIITable {
       public static void main(String[] foo_0) {
        int unused_var_506 = 3 * 7;

          for (int bar_1 = 0; bar_1 < 16; bar_1++) {
             System.out.print(Integer.toHexString(bar_1).toUpperCase() + ": ");
             for (int temp_2 = 0; temp_2 < 8; temp_2++) {
                int y_3 = bar_1 * 8 + temp_2;
                if (y_3 > 127) {
                   System.out.print("DEL ");
                } else {
                   System.out.print((char)y_3 + " ");
                }
             }
             System.out.println();
          }
       }
    }