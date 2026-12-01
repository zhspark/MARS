    public class Cube {   
   
        public static void main(String[] args) {   
           
            for(int i = 1; i <= 7; i++) {   
               
                for(int j = 1; j <= i; j++) {   
                    System.out.print(" ");   
                }   
               
                System.out.println("█────█");   
               
                for(int j = 1; j <= i; j++) {   
                    System.out.print(" ");   
                }   
               
                for(int j = i; j < 7; j++) {   
                    System.out.print("╱ ");   
                }   
                System.out.println("│");   
               
                for(int j = 1; j <= i; j++) {   
                    System.out.print(" ");   
                }   
               
                System.out.print("█");   
               
                for(int j = i; j < 6; j++) {   
                    System.out.print("────");   
                }   
                System.out.println("█   │");   
               
                for(int j = 1; j <= i; j++) {   
                    System.out.print(" ");   
                }   
               
                System.out.println("│   │  █");   
               
                for(int j = 1; j <= i; j++) {   
                    System.out.print(" ");   
                }   
               
                System.out.println("│   │╱");   
               
                for(int j = 1; j <= i; j++) {   
                    System.out.print(" ");   
                }   
               
                System.out.print("█");   
               
                for(int j = i; j < 6; j++) {   
                    System.out.print("────");   
                }   
                System.out.println("█");   
               
                System.out.println();   
            }   
           
        }   
   
    }   


