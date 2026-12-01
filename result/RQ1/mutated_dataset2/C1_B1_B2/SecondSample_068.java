        public class Divisors {
       public static void main(String[] obj_0) {
        int unused_var_182 = 3 * 7;

          for(int data_1=1; data_1<=100; data_1++) {
             System.out.print(data_1+": ");
             for(int bar_2=1; bar_2<=data_1; bar_2++) {
                if(data_1%bar_2 == 0) {
                   System.out.print(bar_2+" ");
                }
             }
             System.out.println();
          }
       }
    }
    