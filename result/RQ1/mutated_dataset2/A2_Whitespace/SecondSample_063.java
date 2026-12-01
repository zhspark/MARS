    public class InventorySequence {   
       public static void main(String[] args) {   
           int[] sequence = new int[1000];   
           sequence[0] = 0;   
           int currentIndex = 1;   
           while(currentIndex < 1000) {   
               int count = 0;   
               for(int j = 0; j < currentIndex; j++) {   
                   if(sequence[j] == sequence[currentIndex-1])   
                       count++;   
               }   
               sequence[currentIndex] = count;   
               if(count == 0) {   
                   sequence[currentIndex] = 0;   
                   currentIndex++;   
               }   
               else {   
                   currentIndex++;   
               }   
           }   
           for(int k = 0; k < 1000; k++)   
               System.out.println(sequence[k]);   
       }   
    }   


