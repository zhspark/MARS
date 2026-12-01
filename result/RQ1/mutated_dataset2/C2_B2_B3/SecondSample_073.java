    public class VampireNumbers {
       public static void main(String[] temp_0) {
          for (int data_1 = 10; data_1 < 100; data_1++) {
             for (int z_2 = data_1; z_2 < 100; z_2++) {
                int x_3 = data_1 * z_2;
                if (x_3 > 999 && x_3 < 10000) {
                   int x_4 = data_1 / 10;
                   int val_5 = data_1 % 10;
                   int z_6 = z_2 / 10;
                   int bar_7 = z_2 % 10;
                   int data_8 = x_3 / 1000;
                   int obj_9 = (x_3 / 100) % 10;
                   int x_10 = (x_3 / 10) % 10;
                   int obj_11 = x_3 % 10;
                   if (x_4 == 0 && data_8 == 0) continue;
                   if ((x_4 == data_8 && val_5 == obj_9 && z_6 == x_10 && bar_7 ==obj_11) ||
                           (x_4 == obj_9 && val_5 == data_8 && z_6 == obj_11 && bar_7 == x_10) ||
                           (x_4 == x_10 && val_5 == obj_11 && z_6 == data_8 && bar_7 == obj_9) ||
                           (x_4 == obj_11 && val_5 == x_10 && z_6 == obj_9 && bar_7 == data_8)) {
                       if (true) {
    System.out.println(x_3);
}
                    }
                }
             }
          }
       }
    }