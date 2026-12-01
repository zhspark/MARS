    class Main {
      public static void main(String[] z_0) {
        int bar_1 = 1;
        for (int val_2 = 0; val_2 < 7; val_2++) {
          drawCube(bar_1);
          System.out.println();
          bar_1++;
        }
      }
  
      public static void drawCube(int temp_3) {
        StringBuilder z_4 = new StringBuilder();
    
        // Top horizontal edge
        z_4.append("█");
        for (int val_2 = 0; val_2 < temp_3 - 1; val_2++) {
          z_4.append("─");
        }
        z_4.append("█");
        z_4.append("\n");
    
        // Top left diagonal
        for (int val_2 = 0; val_2 < temp_3 - 1; val_2++) {
          z_4.append(getSpaces(val_2));
          z_4.append("╱");
          z_4.append(getSpaces(temp_3 - 2 - val_2));
          z_4.append("│");
          z_4.append("\n");
        }
    
        // Top right diagonal
        z_4.append(getSpaces(temp_3 - 1));
        z_4.append("╱");
        z_4.append("\n");
    
        // Middle horizontal
        for (int val_2 = 0; val_2 < temp_3 - 1; val_2++) {
          z_4.append("│");
          z_4.append(getSpaces(temp_3 - 1));
          z_4.append("│");
          z_4.append("\n");
        }
    
        // Bottom left diagonal
        z_4.append(getSpaces(temp_3 - 1));
        z_4.append("└");
        for (int val_2 = 0; val_2 < temp_3 - 1; val_2++) {
          z_4.append("─");
        }
        z_4.append("╲");
        z_4.append("\n");
    
        // Bottom right diagonal
        for (int val_2 = 0; val_2 < temp_3 - 1; val_2++) {
          z_4.append(getSpaces(temp_3 - 1 - val_2));
          z_4.append("│");
          z_4.append(getSpaces(val_2));
          z_4.append("╲");
          z_4.append("\n");
        }
    
        // Bottom horizontal edge
        z_4.append("█");
        for (int val_2 = 0; val_2 < temp_3 - 1; val_2++) {
          z_4.append("─");
        }
        z_4.append("█");
    
        System.out.print(z_4.toString());
      }
  
      public static String getSpaces(int temp_5) {
        StringBuilder z_4 = new StringBuilder();
        for (int val_2 = 0; val_2 < temp_5; val_2++) {
          z_4.append(" ");
        }
        return z_4.toString();
      }
    }