    public class LeapYear {
       public static void main(String[] x_0) {
          int bar_1 = 1800;
          int bar_2 = 2400;
          for(int bar_3=bar_1; bar_3<=bar_2; bar_3++) {
             if (bar_3 % 4 == 0) {
                if (bar_3 % 100 == 0) {
                   if (bar_3 % 400 == 0) {
                      System.out.print(bar_3 + ", ");
                   }
                }
                else {
                   if (true) {
    System.out.print(bar_3 + ", ");
}
                }
             }
          }
       }
    }