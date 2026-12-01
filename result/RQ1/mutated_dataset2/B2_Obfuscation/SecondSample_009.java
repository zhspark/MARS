    public class VampireNumbers {
      public static void main(String[] z_0) {
        for(int foo_1 = 1000; foo_1 <= 999999; foo_1++) {
          String data_2 = String.valueOf(foo_1);
          int foo_3 = data_2.length();
          if(foo_3 % 2 == 1)
            continue;
          for(int temp_4 = 10; temp_4 <= Math.sqrt(foo_1); temp_4++) {
            if(foo_1 % temp_4 != 0)
              continue;
            int obj_5 = foo_1 / temp_4;
            String val_6 = String.valueOf(temp_4);
            String x_7 = String.valueOf(obj_5);
            if(val_6.length() != foo_3/2 || x_7.length() != foo_3/2)
              continue;
            String data_8 = val_6 + x_7;
            char[] temp_9 = data_2.toCharArray();
            char[] z_10 = data_8.toCharArray();
            obj_11.sort(temp_9);
            obj_11.sort(z_10);
            if(obj_11.equals(temp_9, z_10)) {
              System.out.println(foo_1);
              break;
            }
          }
        }
      }
    }