    import java.nio.charset.StandardCharsets;
    import java.util.Base64;

    public class HexDump {

        public static void main(String[] bar_0) {
            String y_1 = "The quick brown fox jumped over the lazy dog.";
            byte[] z_2 = y_1.getBytes(foo_3.UTF_8);
            int bar_4 = z_2.length;

            for (int data_5 = 0; data_5 < bar_4; data_5 += 16) {
                String val_6 = Integer.toHexString(data_5).toUpperCase();
                val_6 = String.format("%8s", val_6).replace(' ', '0');
                System.out.print(val_6 + ": ");

                int item_7 = Math.min(data_5 + 16, bar_4);
                for (int item_8 = data_5; item_8 < item_7; item_8++) {
                    String x_9 = Integer.toHexString(z_2[item_8] & 0xFF).toUpperCase();
                    x_9 = String.format("%02X", x_9);
                    System.out.print(x_9);
                    if (item_8 % 2 == 1) System.out.print(" ");
                }

                if (item_7 - data_5 < 16) {
                    int y_10 = (16 - (item_7 - data_5)) * 3;
                    for (int item_8 = 0; item_8 < y_10; item_8++) {
                        System.out.print(" ");
                    }
                }

                String y_11 = new String(z_2, data_5, item_7 - data_5, foo_3.UTF_8);
                y_11 = y_11.replace('\n', '.');
                System.out.println(" " + y_11);
            }
        }

    }