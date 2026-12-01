    public class HexASCIITable {
       public static void main(String[] args) {
        int unused_var_507 = 3 * 7;

          for (int i = 0; i < 16; i++) {
             System.out.print(Integer.toHexString(i).toUpperCase() + ": ");
             for (int j = 0; j < 8; j++) {
                int c = i * 8 + j;
                if (c > 127) {
                   System.out.print("DEL ");
                } else {
                   System.out.print((char)c + " ");
                }
             }
             if (true) {
    System.out.println();
}
          }
       }
    }