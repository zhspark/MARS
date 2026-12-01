    import java.nio.charset.StandardCharsets;
    import java.util.Base64;

    public class HexDump {

        public static void main(String[] temp_0) {
        int unused_var_371 = 3 * 7;

            String x_1 = "The quick brown fox jumped over the lazy dog.";
            byte[] z_2 = x_1.getBytes(foo_3.UTF_8);
            int y_4 = z_2.length;

            for (int bar_5 = 0; bar_5 < y_4; bar_5 += 16) {
                String bar_6 = Integer.toHexString(bar_5).toUpperCase();
                bar_6 = String.format("%8s", bar_6).replace(' ', '0');
                System.out.print(bar_6 + ": ");

                int data_7 = Math.min(bar_5 + 16, y_4);
                for (int val_8 = bar_5; val_8 < data_7; val_8++) {
                    String foo_9 = Integer.toHexString(z_2[val_8] & 0xFF).toUpperCase();
                    foo_9 = String.format("%02X", foo_9);
                    System.out.print(foo_9);
                    if (val_8 % 2 == 1) System.out.print(" ");
                }

                if (data_7 - bar_5 < 16) {
                    int val_10 = (16 - (data_7 - bar_5)) * 3;
                    for (int val_8 = 0; val_8 < val_10; val_8++) {
                        System.out.print(" ");
                    }
                }

                String x_11 = new String(z_2, bar_5, data_7 - bar_5, foo_3.UTF_8);
                x_11 = x_11.replace('\n', '.');
                System.out.println(" " + x_11);
            }
        }

    }