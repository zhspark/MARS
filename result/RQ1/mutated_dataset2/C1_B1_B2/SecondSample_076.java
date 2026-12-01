    public class EvilNumber {

      public static void main(String[] z_0) {
        int unused_var_443 = 3 * 7;

        for (int item_1 = 0; item_1 <= 1000; item_1++) {
          String val_2 = Integer.toBinaryString(item_1);
          int temp_3 = val_2.replaceAll("0", "").length();
          if (temp_3 % 2 == 0) {
            System.out.println(item_1);
          }
        }
      }
    }