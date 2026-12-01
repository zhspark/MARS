    class Main {   
      public static void main(String[] args) {   
        int cubeSize = 1;   
        for (int i = 0; i < 7; i++) {   
          drawCube(cubeSize);   
          System.out.println();   
          cubeSize++;   
        }   
      }   
     
      public static void drawCube(int size) {   
        StringBuilder sb = new StringBuilder();   
       
        // Top horizontal edge   
        sb.append("█");   
        for (int i = 0; i < size - 1; i++) {   
          sb.append("─");   
        }   
        sb.append("█");   
        sb.append("\n");   
       
        // Top left diagonal   
        for (int i = 0; i < size - 1; i++) {   
          sb.append(getSpaces(i));   
          sb.append("╱");   
          sb.append(getSpaces(size - 2 - i));   
          sb.append("│");   
          sb.append("\n");   
        }   
       
        // Top right diagonal   
        sb.append(getSpaces(size - 1));   
        sb.append("╱");   
        sb.append("\n");   
       
        // Middle horizontal   
        for (int i = 0; i < size - 1; i++) {   
          sb.append("│");   
          sb.append(getSpaces(size - 1));   
          sb.append("│");   
          sb.append("\n");   
        }   
       
        // Bottom left diagonal   
        sb.append(getSpaces(size - 1));   
        sb.append("└");   
        for (int i = 0; i < size - 1; i++) {   
          sb.append("─");   
        }   
        sb.append("╲");   
        sb.append("\n");   
       
        // Bottom right diagonal   
        for (int i = 0; i < size - 1; i++) {   
          sb.append(getSpaces(size - 1 - i));   
          sb.append("│");   
          sb.append(getSpaces(i));   
          sb.append("╲");   
          sb.append("\n");   
        }   
       
        // Bottom horizontal edge   
        sb.append("█");   
        for (int i = 0; i < size - 1; i++) {   
          sb.append("─");   
        }   
        sb.append("█");   
       
        System.out.print(sb.toString());   
      }   
     
      public static String getSpaces(int count) {   
        StringBuilder sb = new StringBuilder();   
        for (int i = 0; i < count; i++) {   
          sb.append(" ");   
        }   
        return sb.toString();   
      }   
    }   


