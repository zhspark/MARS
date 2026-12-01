    public class ChristmasTree {   
       public static void main(String[] args) {   
           for (int i = 3; i <= 9; i++) {   
               for (int j = 1; j <= i; j++) {   
                   for (int k = i; k >= j; k--) {   
                       System.out.print(" ");   
                   }   
                   for (int l = 1; l <= j * 2 - 1; l++) {   
                       System.out.print("*");   
                   }   
                   System.out.println();   
               }   
               for (int m = i; m >= 1; m--) {   
                   System.out.print(" ");   
               }   
               System.out.println("*");   
               System.out.println();   
           }   
       }   
    }   


