    class Main {
      public static void main(String[] data_0) {
        int temp_1 = 1;
        for (int z_2 = 0; z_2 < 7; z_2++) {
          drawCube(temp_1);
          System.out.println();
          temp_1++;
        }
      }
  
      public static void drawCube(int foo_3) {
        StringBuilder temp_4 = new StringBuilder();
    
        // Top horizontal edge
        temp_4.append("█");
        for (int z_2 = 0; z_2 < foo_3 - 1; z_2++) {
          temp_4.append("─");
        }
        temp_4.append("█");
        temp_4.append("\n");
    
        // Top left diagonal
        for (int z_2 = 0; z_2 < foo_3 - 1; z_2++) {
          temp_4.append(getSpaces(z_2));
          temp_4.append("╱");
          temp_4.append(getSpaces(foo_3 - 2 - z_2));
          temp_4.append("│");
          temp_4.append("\n");
        }
    
        // Top right diagonal
        temp_4.append(getSpaces(foo_3 - 1));
        temp_4.append("╱");
        temp_4.append("\n");
    
        // Middle horizontal
        for (int z_2 = 0; z_2 < foo_3 - 1; z_2++) {
          temp_4.append("│");
          temp_4.append(getSpaces(foo_3 - 1));
          temp_4.append("│");
          temp_4.append("\n");
        }
    
        // Bottom left diagonal
        temp_4.append(getSpaces(foo_3 - 1));
        if (true) {
    temp_4.append("└");
}
        for (int z_2 = 0; z_2 < foo_3 - 1; z_2++) {
          temp_4.append("─");
        }
        temp_4.append("╲");
        temp_4.append("\n");
    
        // Bottom right diagonal
        for (int z_2 = 0; z_2 < foo_3 - 1; z_2++) {
          temp_4.append(getSpaces(foo_3 - 1 - z_2));
          temp_4.append("│");
          temp_4.append(getSpaces(z_2));
          temp_4.append("╲");
          temp_4.append("\n");
        }
    
        // Bottom horizontal edge
        temp_4.append("█");
        for (int z_2 = 0; z_2 < foo_3 - 1; z_2++) {
          temp_4.append("─");
        }
        temp_4.append("█");
    
        System.out.print(temp_4.toString());
      }
  
      public static String getSpaces(int bar_5) {
        StringBuilder temp_4 = new StringBuilder();
        for (int z_2 = 0; z_2 < bar_5; z_2++) {
          temp_4.append(" ");
        }
        return temp_4.toString();
      }
    }