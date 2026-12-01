    public class Cube {

        public static void main(String[] x_0) {
        int unused_var_416 = 3 * 7;

        
            for(int foo_1 = 1; foo_1 <= 7; foo_1++) {
            
                for(int val_2 = 1; val_2 <= foo_1; val_2++) {
                    System.out.print(" ");
                }
            
                System.out.println("█────█");
            
                for(int val_2 = 1; val_2 <= foo_1; val_2++) {
                    System.out.print(" ");
                }
            
                for(int val_2 = foo_1; val_2 < 7; val_2++) {
                    System.out.print("╱ ");
                }
                System.out.println("│");
            
                for(int val_2 = 1; val_2 <= foo_1; val_2++) {
                    System.out.print(" ");
                }
            
                System.out.print("█");
            
                for(int val_2 = foo_1; val_2 < 6; val_2++) {
                    System.out.print("────");
                }
                System.out.println("█   │");
            
                for(int val_2 = 1; val_2 <= foo_1; val_2++) {
                    System.out.print(" ");
                }
            
                System.out.println("│   │  █");
            
                for(int val_2 = 1; val_2 <= foo_1; val_2++) {
                    System.out.print(" ");
                }
            
                System.out.println("│   │╱");
            
                for(int val_2 = 1; val_2 <= foo_1; val_2++) {
                    System.out.print(" ");
                }
            
                System.out.print("█");
            
                for(int val_2 = foo_1; val_2 < 6; val_2++) {
                    System.out.print("────");
                }
                System.out.println("█");
            
                System.out.println();
            }
        
        }

    }