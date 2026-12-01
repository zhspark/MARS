    public class Main {   
      public static void main(String[] args) {   
        int bottles = 99;   
        String word = "bottles";   
        while (bottles > 0) {   
          if (bottles == 1) {   
            word = "bottle";   
          }   
          System.out.println(bottles + " " + word + " of beer on the wall, " + bottles + " " + word + " of beer.");   
          bottles--;   
          if (bottles == 1) {   
            word = "bottle";   
          }   
          if (bottles == 0) {   
            System.out.println("Take one down and pass it around, no more bottles of beer on the wall.");   
          } else {   
            System.out.println("Take one down and pass it around, " + bottles + " " + word + " of beer on the wall.");   
          }   
        }   
        System.out.println("No more bottles of beer on the wall, no more bottles of beer.");   
        System.out.println("Go to the store and buy some more, 99 bottles of beer on the wall.");   
      }   
    }   


