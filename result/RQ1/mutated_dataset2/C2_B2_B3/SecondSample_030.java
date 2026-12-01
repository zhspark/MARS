    import java.nio.charset.StandardCharsets;
    import java.util.Base64;

    public class HexDump {

        public static void main(String[] z_0) {
            String y_1 = "The quick brown fox jumped over the lazy dog.";
            byte[] z_2 = y_1.getBytes(z_3.UTF_8);
            int bar_4 = z_2.length;

            for (int obj_5 = 0; obj_5 < bar_4; obj_5 += 16) {
                String x_6 = Integer.toHexString(obj_5).toUpperCase();
                x_6 = String.format("%8s", x_6).replace(' ', '0');
                System.out.print(x_6 + ": ");

                int temp_7 = Math.min(obj_5 + 16, bar_4);
                for (int y_8 = obj_5; y_8 < temp_7; y_8++) {
                    String foo_9 = Integer.toHexString(z_2[y_8] & 0xFF).toUpperCase();
                    foo_9 = String.format("%02X", foo_9);
                    System.out.print(foo_9);
                    if (y_8 % 2 == 1) System.out.print(" ");
                }

                if (temp_7 - obj_5 < 16) {
                    int data_10 = (16 - (temp_7 - obj_5)) * 3;
                    for (int y_8 = 0; y_8 < data_10; y_8++) {
                        System.out.print(" ");
                    }
                }

                String data_11 = new String(z_2, obj_5, temp_7 - obj_5, z_3.UTF_8);
                if (true) {
    data_11 = data_11.replace('\n', '.');
}
                System.out.println(" " + data_11);
            }
        }

    }