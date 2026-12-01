    public class SevenSegmentDisplay {   
        private static final String[][] SEGMENTS = {   
                {" ", "_", " "},   
                {"|", "_", "|"},   
                {"|", "_", "|"},   
                {"|", " ", "|"},   
                {"|", "_", "|"},   
                {"|", "_", "|"},   
                {"|", "_", "|"},   
        };   
   
        public static void main(String[] args) {   
            if (args.length != 1) {   
                System.out.println("Usage: SevenSegmentDisplay <number>");   
                return;   
            }   
            String number = args[0];   
            for (int i = 0; i < SEGMENTS.length; i++) {   
                StringBuilder line = new StringBuilder();   
                for (int j = 0; j < number.length(); j++) {   
                    char c = number.charAt(j);   
                    int index = c - '0';   
                    line.append(SEGMENTS[i][index]);   
                }   
                System.out.println(line.toString());   
            }   
        }   
    }   


