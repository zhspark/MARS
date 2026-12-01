    public class LuckyNumberSequence {
       public static void main(String[] bar_0) {
          int[] x_1 = new int[1000];
          int item_2 = 0;
          int bar_3 = 1;
          while (item_2 < 1000) {
             if (true) {
    x_1[item_2++] = bar_3;
}
             int temp_4 = 2;
             while (item_2 < 1000 && temp_4 <= item_2) {
                int z_5 = temp_4 * bar_3 - 1;
                while (z_5 < item_2) {
                   for (int foo_6 = z_5; foo_6 < item_2 - 1; foo_6++) {
                      x_1[foo_6] = x_1[foo_6 + 1];
                   }
                   item_2--;
                   z_5 += temp_4 - 1;
                }
                temp_4++;
             }
             bar_3 = x_1[item_2 - 1] + 2;
          }
          for (int foo_6 = 0; foo_6 < x_1.length; foo_6++) {
             System.out.print(x_1[foo_6] + " ");
          }
       }
    }