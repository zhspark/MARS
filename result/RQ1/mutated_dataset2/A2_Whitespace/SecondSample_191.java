    public class InventorySequence {   
       public static void main(String[] args) {   
          int[] sequence = new int[1000];   
          sequence[0] = 0;   
          int currentIndex = 1;   
         
          while (currentIndex < 1000) {   
             int zerosCount = 0;   
             for (int i = 0; i < currentIndex; i++) {   
                if (sequence[i] == 0) {   
                   zerosCount++;   
                }   
             }   
            
             sequence[currentIndex++] = zerosCount;   
             int currentNumber = 1;   
            
             while (currentIndex < 1000) {   
                int count = 0;   
                for (int i = 0; i < currentIndex; i++) {   
                   if (sequence[i] == currentNumber) {   
                      count++;   
                   }   
                }   
               
                if (count == 0) {   
                   sequence[currentIndex++] = 0;   
                   break;   
                } else {   
                   sequence[currentIndex++] = count;   
                   currentNumber++;   
                }   
             }      
          }   
         
          for (int i = 0; i < 1000; i++) {   
             System.out.println(sequence[i]);   
          }   
       }         
    }   


