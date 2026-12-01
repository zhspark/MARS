    public class Diamond {   
      public static void main(String[] args) {   
        for (int i = 1; i <= 9; i++) {   
          for (int j = 1; j <= 9 - i; j++) {   
            System.out.print(" ");   
          }   
          for (int j = 1; j <= i * 2 - 1; j++) {   
            System.out.print(j > i ? i * 2 - j : j);   
          }   
          System.out.println();   
        }   
        for (int i = 8; i >= 1; i--) {   
          for (int j = 1; j <= 9 - i; j++) {   
            System.out.print(" ");   
          }   
          for (int j = 1; j <= i * 2 - 1; j++) {   
            System.out.print(j > i ? i * 2 - j : j);   
          }   
          System.out.println();   
        }   
      }   
    }   


