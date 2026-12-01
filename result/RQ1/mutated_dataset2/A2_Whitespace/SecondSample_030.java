    import java.nio.charset.StandardCharsets;   
    import java.util.Base64;   
   
    public class HexDump {   
   
        public static void main(String[] args) {   
            String input = "The quick brown fox jumped over the lazy dog.";   
            byte[] bytes = input.getBytes(StandardCharsets.UTF_8);   
            int length = bytes.length;   
   
            for (int i = 0; i < length; i += 16) {   
                String index = Integer.toHexString(i).toUpperCase();   
                index = String.format("%8s", index).replace(' ', '0');   
                System.out.print(index + ": ");   
   
                int end = Math.min(i + 16, length);   
                for (int j = i; j < end; j++) {   
                    String hex = Integer.toHexString(bytes[j] & 0xFF).toUpperCase();   
                    hex = String.format("%02X", hex);   
                    System.out.print(hex);   
                    if (j % 2 == 1) System.out.print(" ");   
                }   
   
                if (end - i < 16) {   
                    int spaces = (16 - (end - i)) * 3;   
                    for (int j = 0; j < spaces; j++) {   
                        System.out.print(" ");   
                    }   
                }   
   
                String line = new String(bytes, i, end - i, StandardCharsets.UTF_8);   
                line = line.replace('\n', '.');   
                System.out.println(" " + line);   
            }   
        }   
   
    }   


