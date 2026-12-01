    import java.util.Scanner;   
   
    public class BrainfuckInterpreter {   
        public static void main(String[] args) {   
            Scanner input = new Scanner(System.in);   
   
            String[] programs = args;   
            for (String program : programs) {   
                int[] array = new int[30000];   
                int ptr = 0;   
                int length = program.length();   
                int i = 0;   
                while (i < length) {   
                    char c = program.charAt(i);   
                    switch(c) {   
                        case '>': ptr++; break;   
                        case '<': ptr--; break;   
                        case '+': array[ptr]++; break;   
                        case '-': array[ptr]--; break;   
                        case '.': System.out.print((char) array[ptr]); break;   
                        case '[': if (array[ptr] == 0) {   
                                        int depth = 1;   
                                        while (depth != 0) {   
                                            i++;   
                                            char next = program.charAt(i);   
                                            if (next == '[') depth++;   
                                            else if (next == ']') depth--;   
                                        }   
                                   } break;   
                        case ']': if (array[ptr] != 0) {   
                                        int depth = 1;   
                                        while (depth != 0) {   
                                            i--;   
                                            char prev = program.charAt(i);   
                                            if (prev == ']') depth++;   
                                            else if (prev == '[') depth--;   
                                        }   
                                   } break;   
                    }   
                    i++;   
                }   
            }   
        }   
    }   


