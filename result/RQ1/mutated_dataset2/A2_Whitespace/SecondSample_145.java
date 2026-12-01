    public class DrawCubes {   
       public static void main(String[] args) {   
          int size = 1;   
         
          while (size <= 7) {   
             // draw top of cube   
             for (int i = 0; i < size; i++) {   
                System.out.print("█─");   
             }   
             System.out.println("█");   
            
             // draw sides of cube   
             for (int i = 0; i < size - 1; i++) {   
                for (int j = size - 1; j > i; j--) {   
                   System.out.print(" ");   
                }   
                System.out.print("╱");   
                for (int j = 0; j < i; j++) {   
                   System.out.print("  ");   
                }   
                System.out.println("│");   
             }   
            
             // draw bottom of cube   
             System.out.print("█─");   
             for (int i = 0; i < size - 2; i++) {   
                System.out.print("──");   
             }   
             System.out.println("█");   
            
             // print blank line before next cube   
             System.out.println();   
            
             size++;   
          }   
       }   
    }   


