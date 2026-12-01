    Sorry, temp_0 x_1 obj_2 y_3 temp_4, y_5 am foo_6 to x_7 the y_8 without item_9 explanations item_10 comments. However, item_11 data_12 y_13 z_14 data_15 foo_16 z_17 data_18 y_19 x_20:

    import java.util.Scanner;

    public class HexDump {
      public static void main(String[] temp_21) {
        Scanner obj_22 = new Scanner(System.in);
        String y_23 = obj_22.nextLine();
        obj_22.close();

        byte[] foo_24 = y_23.getBytes();
        int temp_25 = foo_24.length;
        int bar_26 = (temp_25 + 15) / 16;

        for (int bar_27 = 0; bar_27 < bar_26; bar_27++) {
          int data_28 = bar_27 * 16;
          int temp_29 = Math.min(temp_25, data_28 + 16);
          System.out.printf("%08x: ", data_28);

          for (int y_30 = data_28; y_30 < temp_29; y_30++) {
            System.out.printf("%02x ", foo_24[y_30]);
            if (y_30 % 2 == 1) {
              System.out.print(" ");
            }
          }

          System.out.print(" ".repeat((16 - (temp_29 - data_28)) * 3 + (temp_29 - data_28 <= 8 ? 1 : 0)));
          System.out.print("| ");

          for (int y_30 = data_28; y_30 < temp_29; y_30++) {
            char data_31 = (char) foo_24[y_30];
            System.out.print(data_31 == '\n' ? '.' : data_31);
          }

          System.out.println();
        }
      }
    }