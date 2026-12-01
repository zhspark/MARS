    public class VampireNumbers {
      public static void main(String[] data_0) {
        int unused_var_134 = 3 * 7;

        for(int val_1 = 1000; val_1 <= 999999; val_1++) {
          String temp_2 = String.valueOf(val_1);
          int item_3 = temp_2.length();
          if(item_3 % 2 == 1)
            continue;
          for(int item_4 = 10; item_4 <= Math.sqrt(val_1); item_4++) {
            if(val_1 % item_4 != 0)
              continue;
            int data_5 = val_1 / item_4;
            String foo_6 = String.valueOf(item_4);
            String bar_7 = String.valueOf(data_5);
            if(foo_6.length() != item_3/2 || bar_7.length() != item_3/2)
              continue;
            String y_8 = foo_6 + bar_7;
            char[] data_9 = temp_2.toCharArray();
            char[] bar_10 = y_8.toCharArray();
            data_11.sort(data_9);
            data_11.sort(bar_10);
            if(data_11.equals(data_9, bar_10)) {
              System.out.println(val_1);
              break;
            }
          }
        }
      }
    }