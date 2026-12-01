    import java.util.Scanner;   
   
    public class BrainfuckInterpreter {   
   
      public static void main(String[] args) {   
   
        char[] program = args[0].toCharArray();   
   
        int[] array = new int[100]; //Assuming infinite array   
   
        int ptr = 0;   
   
        for (int i = 0; i < program.length; i++) {   
   
          switch (program[i]) {   
   
            case '>':   
              ptr++;   
              break;   
   
            case '<':   
              ptr--;   
              break;   
   
            case '+':   
              array[ptr]++;   
              break;   
   
            case '-':   
              array[ptr]--;   
              break;   
   
            case '.':   
              System.out.print((char) array[ptr]);   
              break;   
   
            case '[':   
   
              if (array[ptr] == 0) {   
                i++;   
   
                while (i < program.length) {   
   
                  if (program[i] == '[') {   
                    i++;   
                  } else if (program[i] == ']') {   
                    break;   
                  }   
                }   
              }   
              break;   
   
            case ']':   
   
              if (array[ptr] != 0) {   
   
                i--;   
   
                while (i >= 0) {   
   
                  if (program[i] == ']') {   
                    i--;   
                  } else if (program[i] == '[') {   
                    break;   
                  }   
                }   
              }   
              break;   
   
            default:   
              break;   
          }   
        }   
      }   
    }   


