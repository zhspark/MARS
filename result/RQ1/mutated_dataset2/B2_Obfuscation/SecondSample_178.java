    public class CollatzConjecture {
       public static void main(String[] obj_0) {
          for (int foo_1 = 1; foo_1 <= 1000; foo_1++) {
             int val_2 = 0;
             int item_3 = foo_1;
             while (item_3 != 1) {
                if (item_3 % 2 == 0) {
                   item_3 = item_3 / 2;
                } else {
                   item_3 = item_3 * 3 + 1;
                }
                val_2++;
             }
             System.out.println(val_2);
          }
       }
    }