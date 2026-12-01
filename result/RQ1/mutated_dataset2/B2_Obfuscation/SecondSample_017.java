    public class Cube {

        public static void main(String[] item_0) {
        
            for(int bar_1 = 1; bar_1 <= 7; bar_1++) {
            
                for(int temp_2 = 1; temp_2 <= bar_1; temp_2++) {
                    System.out.print(" ");
                }
            
                System.out.println("█────█");
            
                for(int temp_2 = 1; temp_2 <= bar_1; temp_2++) {
                    System.out.print(" ");
                }
            
                for(int temp_2 = bar_1; temp_2 < 7; temp_2++) {
                    System.out.print("╱ ");
                }
                System.out.println("│");
            
                for(int temp_2 = 1; temp_2 <= bar_1; temp_2++) {
                    System.out.print(" ");
                }
            
                System.out.print("█");
            
                for(int temp_2 = bar_1; temp_2 < 6; temp_2++) {
                    System.out.print("────");
                }
                System.out.println("█   │");
            
                for(int temp_2 = 1; temp_2 <= bar_1; temp_2++) {
                    System.out.print(" ");
                }
            
                System.out.println("│   │  █");
            
                for(int temp_2 = 1; temp_2 <= bar_1; temp_2++) {
                    System.out.print(" ");
                }
            
                System.out.println("│   │╱");
            
                for(int temp_2 = 1; temp_2 <= bar_1; temp_2++) {
                    System.out.print(" ");
                }
            
                System.out.print("█");
            
                for(int temp_2 = bar_1; temp_2 < 6; temp_2++) {
                    System.out.print("────");
                }
                System.out.println("█");
            
                System.out.println();
            }
        
        }

    }