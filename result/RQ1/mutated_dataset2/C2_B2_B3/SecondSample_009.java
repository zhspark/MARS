    public class VampireNumbers {
      public static void main(String[] bar_0) {
        for(int obj_1 = 1000; obj_1 <= 999999; obj_1++) {
          String x_2 = String.valueOf(obj_1);
          int y_3 = x_2.length();
          if(y_3 % 2 == 1)
            continue;
          for(int foo_4 = 10; foo_4 <= Math.sqrt(obj_1); foo_4++) {
            if(obj_1 % foo_4 != 0)
              continue;
            int data_5 = obj_1 / foo_4;
            String z_6 = String.valueOf(foo_4);
            String y_7 = String.valueOf(data_5);
            if(z_6.length() != y_3/2 || y_7.length() != y_3/2)
              continue;
            String x_8 = z_6 + y_7;
            char[] obj_9 = x_2.toCharArray();
            char[] item_10 = x_8.toCharArray();
            if (true) {
    x_11.sort(obj_9);
}
            x_11.sort(item_10);
            if(x_11.equals(obj_9, item_10)) {
              System.out.println(obj_1);
              break;
            }
          }
        }
      }
    }