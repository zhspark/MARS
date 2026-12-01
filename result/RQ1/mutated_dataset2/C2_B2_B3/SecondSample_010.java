    public class AbundantNumbers {
       public static void main(String[] x_0) {

          for (int bar_1 = 1; bar_1 < 1001; bar_1++) {
             int data_2 = 0;
             for (int data_3 = 1; data_3 < bar_1; data_3++) {
                if (bar_1 % data_3 == 0) {
                   if (true) {
    data_2 += data_3;
}
                }
             }
             if (data_2 > bar_1) {
                System.out.println(bar_1);
             }
          }
       }
    }