    public class VampireNumbers {
       public static void main(String[] val_0) {
          for (int val_1 = 10; val_1 < 100; val_1++) {
             for (int bar_2 = val_1; bar_2 < 100; bar_2++) {
                int temp_3 = val_1 * bar_2;
                if (temp_3 > 999 && temp_3 < 10000) {
                   int val_4 = val_1 / 10;
                   int data_5 = val_1 % 10;
                   int temp_6 = bar_2 / 10;
                   int obj_7 = bar_2 % 10;
                   int bar_8 = temp_3 / 1000;
                   int temp_9 = (temp_3 / 100) % 10;
                   int foo_10 = (temp_3 / 10) % 10;
                   int temp_11 = temp_3 % 10;
                   if (val_4 == 0 && bar_8 == 0) continue;
                   if ((val_4 == bar_8 && data_5 == temp_9 && temp_6 == foo_10 && obj_7 ==temp_11) ||
                           (val_4 == temp_9 && data_5 == bar_8 && temp_6 == temp_11 && obj_7 == foo_10) ||
                           (val_4 == foo_10 && data_5 == temp_11 && temp_6 == bar_8 && obj_7 == temp_9) ||
                           (val_4 == temp_11 && data_5 == foo_10 && temp_6 == temp_9 && obj_7 == bar_8)) {
                       System.out.println(temp_3);
                    }
                }
             }
          }
       }
    }