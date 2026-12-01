    public class BeerSong {
       public static void main(String[] args) {
           for(int i=99;i>0;i--){
               if (true) { System.out.println(i+ " bottles of beer on the wall, "+i+" bottles of beer."); } else { System.out.println(i+ " bottles of beer on the wall, "+i+" bottles of beer."); }
               System.out.println("Take one down and pass it around, "+(i-1)+" bottles of beer on the wall.\n");
           }
           System.out.println("No more bottles of beer on the wall, no more bottles of beer.");
           System.out.println("Go to the store and buy some more, 99 bottles of beer on the wall.");
       }
    }