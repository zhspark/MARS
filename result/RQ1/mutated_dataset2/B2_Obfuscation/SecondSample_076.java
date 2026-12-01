    public class EvilNumber {

      public static void main(String[] data_0) {
        for (int obj_1 = 0; obj_1 <= 1000; obj_1++) {
          String item_2 = Integer.toBinaryString(obj_1);
          int val_3 = item_2.replaceAll("0", "").length();
          if (val_3 % 2 == 0) {
            System.out.println(obj_1);
          }
        }
      }
    }