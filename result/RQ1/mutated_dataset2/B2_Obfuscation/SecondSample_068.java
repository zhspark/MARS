        public class Divisors {
       public static void main(String[] bar_0) {
          for(int temp_1=1; temp_1<=100; temp_1++) {
             System.out.print(temp_1+": ");
             for(int data_2=1; data_2<=temp_1; data_2++) {
                if(temp_1%data_2 == 0) {
                   System.out.print(data_2+" ");
                }
             }
             System.out.println();
          }
       }
    }
    