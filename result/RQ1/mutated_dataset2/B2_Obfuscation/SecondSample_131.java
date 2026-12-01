    public class NivenNumbers {
       public static void main(String[] obj_0) {
          for(int bar_1=1; bar_1<=10000; bar_1++){
             int y_2 = 0;
             int foo_3 = bar_1;
             while(foo_3 != 0){
                int foo_4 = foo_3 % 10;
                y_2 += foo_4;
                foo_3 /= 10;
             }
             if(bar_1 % y_2 == 0){
                System.out.println(bar_1);
             }
          }
       }
    }