    import java.util.Scanner;   
   
    public class SevenSegmentDisplay {   
   
        public static void main(String[] args) {   
            Scanner scanner = new Scanner(System.in);   
            String input = scanner.nextLine();   
            String[] output = new String[3];   
   
            for (int i = 0; i < input.length(); i++) {   
                int digit = Integer.parseInt(String.valueOf(input.charAt(i)));   
   
                switch (digit) {   
                    case 0:   
                        output[0] += " _ ";   
                        output[1] += "| |";   
                        output[2] += "|_|";   
                        break;   
                    case 1:   
                        output[0] += "   ";   
                        output[1] += "  |";   
                        output[2] += "  |";   
                        break;   
                    case 2:   
                        output[0] += " _ ";   
                        output[1] += " _|";   
                        output[2] += "|_ ";   
                        break;   
                    case 3:   
                        output[0] += " _ ";   
                        output[1] += " _|";   
                        output[2] += " _|";   
                        break;   
                    case 4:   
                        output[0] += "   ";   
                        output[1] += "|_|";   
                        output[2] += "  |";   
                        break;   
                    case 5:   
                        output[0] += " _ ";   
                        output[1] += "|_ ";   
                        output[2] += " _|";   
                        break;   
                    case 6:   
                        output[0] += " _ ";   
                        output[1] += "|_ ";   
                        output[2] += "|_|";   
                        break;   
                    case 7:   
                        output[0] += " _ ";   
                        output[1] += "  |";   
                        output[2] += "  |";   
                        break;   
                    case 8:   
                        output[0] += " _ ";   
                        output[1] += "|_|";   
                        output[2] += "|_|";   
                        break;   
                    case 9:   
                        output[0] += " _ ";   
                        output[1] += "|_|";   
                        output[2] += " _|";   
                        break;   
                }   
            }   
   
            System.out.println(output[0]);   
            System.out.println(output[1]);   
            System.out.println(output[2]);   
        }   
   
    }   


