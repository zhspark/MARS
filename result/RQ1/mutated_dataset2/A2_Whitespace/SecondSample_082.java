    public class ChristmasTree {   
        public static void main(String[] args) {   
            for (int i = 3; i <= 9; i += 2) {   
                int spaces = i / 2;   
                for (int j = 1; j <= i; j += 2) {   
                    // print spaces   
                    for (int k = 1; k <= spaces; k++) {   
                        System.out.print(" ");   
                    }   
                    // print asterisks   
                    for (int k = 1; k <= j; k++) {   
                        System.out.print("*");   
                    }   
                    System.out.println();   
                    spaces--;   
                }   
                // print trunk   
                int trunkSpaces = i / 2;   
                for (int j = 1; j <= 2; j++) {   
                    for (int k = 1; k <= trunkSpaces; k++) {   
                        System.out.print(" ");   
                    }   
                    System.out.println("*");   
                }   
                System.out.println();   
            }   
        }   
    }   


