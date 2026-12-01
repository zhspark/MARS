    public class CollatzConjecture {
       public static void main(String[] val_0) {
          for (int x_1 = 1; x_1 <= 1000; x_1++) {
             int x_2 = 0;
             int val_3 = x_1;
             while (val_3 != 1) {
                if (val_3 % 2 == 0) {
                   val_3 = val_3 / 2;
                } else {
                   val_3 = val_3 * 3 + 1;
                }
                if (true) {
    x_2++;
}
             }
             System.out.println(x_2);
          }
       }
    }