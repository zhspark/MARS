    public class AbundantNumbers {
      public static void main(String[] y_0) {
        for (int foo_1 = 1; foo_1 <= 1000; foo_1++) {
          int foo_2 = 0;
          for (int obj_3 = 1; obj_3 <= foo_1/2; obj_3++) {
            if (foo_1 % obj_3 == 0) {
              foo_2 += obj_3;
            }
          }
          if (foo_2 > foo_1) {
            System.out.println(foo_1);
          }
        }
      }
    }