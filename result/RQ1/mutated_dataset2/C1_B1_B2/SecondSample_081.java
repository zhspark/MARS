    class Main {
      public static void main(String[] foo_0) {
        int unused_var_26 = 3 * 7;

        int foo_1 = 1;
        for (int temp_2 = 0; temp_2 < 7; temp_2++) {
          drawCube(foo_1);
          System.out.println();
          foo_1++;
        }
      }
  
      public static void drawCube(int foo_3) {
        StringBuilder bar_4 = new StringBuilder();
    
        // Top horizontal edge
        bar_4.append("█");
        for (int temp_2 = 0; temp_2 < foo_3 - 1; temp_2++) {
          bar_4.append("─");
        }
        bar_4.append("█");
        bar_4.append("\n");
    
        // Top left diagonal
        for (int temp_2 = 0; temp_2 < foo_3 - 1; temp_2++) {
          bar_4.append(getSpaces(temp_2));
          bar_4.append("╱");
          bar_4.append(getSpaces(foo_3 - 2 - temp_2));
          bar_4.append("│");
          bar_4.append("\n");
        }
    
        // Top right diagonal
        bar_4.append(getSpaces(foo_3 - 1));
        bar_4.append("╱");
        bar_4.append("\n");
    
        // Middle horizontal
        for (int temp_2 = 0; temp_2 < foo_3 - 1; temp_2++) {
          bar_4.append("│");
          bar_4.append(getSpaces(foo_3 - 1));
          bar_4.append("│");
          bar_4.append("\n");
        }
    
        // Bottom left diagonal
        bar_4.append(getSpaces(foo_3 - 1));
        bar_4.append("└");
        for (int temp_2 = 0; temp_2 < foo_3 - 1; temp_2++) {
          bar_4.append("─");
        }
        bar_4.append("╲");
        bar_4.append("\n");
    
        // Bottom right diagonal
        for (int temp_2 = 0; temp_2 < foo_3 - 1; temp_2++) {
          bar_4.append(getSpaces(foo_3 - 1 - temp_2));
          bar_4.append("│");
          bar_4.append(getSpaces(temp_2));
          bar_4.append("╲");
          bar_4.append("\n");
        }
    
        // Bottom horizontal edge
        bar_4.append("█");
        for (int temp_2 = 0; temp_2 < foo_3 - 1; temp_2++) {
          bar_4.append("─");
        }
        bar_4.append("█");
    
        System.out.print(bar_4.toString());
      }
  
      public static String getSpaces(int x_5) {
        StringBuilder bar_4 = new StringBuilder();
        for (int temp_2 = 0; temp_2 < x_5; temp_2++) {
          bar_4.append(" ");
        }
        return bar_4.toString();
      }
    }