    public class InventorySequence {   
      public static void main(String[] args) {   
        int[] sequence = new int[1000];   
        sequence[0] = 0;   
        int index = 1;   
        while (index < 1000) {   
          int current = sequence[index - 1];   
          int count = 0;   
          for (int i = 0; i < index; i++) {   
            if (sequence[i] == current) {   
              count++;   
            }   
          }   
          sequence[index] = count;   
          index++;   
          if (!inArray(current, sequence, index - 1)) {   
            sequence[index] = 0;   
            index++;   
          }   
        }   
        for (int i = 0; i < 1000; i++) {   
          System.out.println(sequence[i]);   
        }   
      }   
   
      public static boolean inArray(int value, int[] array, int endIndex) {   
        for (int i = 0; i < endIndex; i++) {   
          if (array[i] == value) {   
            return true;   
          }   
        }   
        return false;   
      }   
    }   


