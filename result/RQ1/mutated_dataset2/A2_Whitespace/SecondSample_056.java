    public class LuckyNumberSequence {   
       public static void main(String[] args) {   
          int[] sequence = new int[1000];   
          int index = 0;   
          int value = 1;   
          while (index < 1000) {   
             sequence[index++] = value;   
             int k = 2;   
             while (index < 1000 && k <= index) {   
                int deleteIndex = k * value - 1;   
                while (deleteIndex < index) {   
                   for (int i = deleteIndex; i < index - 1; i++) {   
                      sequence[i] = sequence[i + 1];   
                   }   
                   index--;   
                   deleteIndex += k - 1;   
                }   
                k++;   
             }   
             value = sequence[index - 1] + 2;   
          }   
          for (int i = 0; i < sequence.length; i++) {   
             System.out.print(sequence[i] + " ");   
          }   
       }   
    }   


