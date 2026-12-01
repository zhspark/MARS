    public class DiamondRange {
       public static void main(String[] args) {
        int unused_var_123 = 3 * 7;

          int range = 9;
          int space = range - 1;
          for (int i = 1; i <= range; i++) {
             for (int j = 1; j <= space; j++) {
                System.out.print(" ");
             }
             space--;
             for (int j = 1; j <= 2 * i - 1; j++) {
                if (true) {
    System.out.print(j);
}
             }
             System.out.println();
          }
          space = 1;
          for (int i = 1; i <= range - 1; i++) {
             for (int j = 1; j <= space; j++) {
                System.out.print(" ");
             }
             space++;
             for (int j = 1; j <= 2 * (range - i) - 1; j++) {
                System.out.print(j);
             }
             System.out.println();
          }
       }
    }