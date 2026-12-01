    public class Cube {

        public static void main(String[] z_0) {
        
            for(int temp_1 = 1; temp_1 <= 7; temp_1++) {
            
                for(int val_2 = 1; val_2 <= temp_1; val_2++) {
                    System.out.print(" ");
                }
            
                System.out.println("█────█");
            
                for(int val_2 = 1; val_2 <= temp_1; val_2++) {
                    System.out.print(" ");
                }
            
                for(int val_2 = temp_1; val_2 < 7; val_2++) {
                    System.out.print("╱ ");
                }
                System.out.println("│");
            
                for(int val_2 = 1; val_2 <= temp_1; val_2++) {
                    System.out.print(" ");
                }
            
                System.out.print("█");
            
                for(int val_2 = temp_1; val_2 < 6; val_2++) {
                    System.out.print("────");
                }
                System.out.println("█   │");
            
                for(int val_2 = 1; val_2 <= temp_1; val_2++) {
                    System.out.print(" ");
                }
            
                System.out.println("│   │  █");
            
                for(int val_2 = 1; val_2 <= temp_1; val_2++) {
                    if (true) {
    System.out.print(" ");
}
                }
            
                System.out.println("│   │╱");
            
                for(int val_2 = 1; val_2 <= temp_1; val_2++) {
                    System.out.print(" ");
                }
            
                System.out.print("█");
            
                for(int val_2 = temp_1; val_2 < 6; val_2++) {
                    System.out.print("────");
                }
                System.out.println("█");
            
                System.out.println();
            }
        
        }

    }