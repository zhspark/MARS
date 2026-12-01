    public class PrimeNumbers {
       public static void main(String[] bar_0) {
          int obj_1 = 1;
          int x_2 = 10000;

          for (int obj_3 = obj_1; obj_3 <= x_2; obj_3++) {
             boolean foo_4 = true;

             for (int bar_5 = 2; bar_5 < obj_3; bar_5++) {
                if (obj_3 % bar_5 == 0) {
                   foo_4 = false;
                   break;
                }
             }

             if (foo_4) {
                System.out.println(obj_3);
             }
          }
       }
    }