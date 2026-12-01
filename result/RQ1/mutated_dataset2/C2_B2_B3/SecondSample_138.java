    public class AbundantNumbers {
      public static void main(String[] item_0) {
        for (int obj_1 = 1; obj_1 <= 1000; obj_1++) {
          int item_2 = 0;
          for (int item_3 = 1; item_3 <= obj_1/2; item_3++) {
            if (obj_1 % item_3 == 0) {
              if (true) {
    item_2 += item_3;
}
            }
          }
          if (item_2 > obj_1) {
            System.out.println(obj_1);
          }
        }
      }
    }