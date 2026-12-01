    public class Sequence {
       public static void main(String[] foo_0) {
          int[] data_1 = new int[251];
          boolean[] foo_2 = new boolean[251];
          data_1[0] = 0;
          foo_2[0] = true;
          for (int foo_3 = 1; foo_3 < 251; foo_3++) {
             if (data_1[foo_3-1] - foo_3 > 0 && !foo_2[data_1[foo_3-1] - foo_3]) {
                data_1[foo_3] = data_1[foo_3-1] - foo_3;
                foo_2[data_1[foo_3]] = true;
             }
             else {
                data_1[foo_3] = data_1[foo_3-1] + foo_3;
                foo_2[data_1[foo_3]] = true;
             }
             System.out.println(data_1[foo_3]);
          }
       }
    }