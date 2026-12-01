    public class Main {   
       public static void main(String[] args) {   
          int[] sequence = new int[251];   
          sequence[0] = 0;   
          for (int i = 1; i <= 250; i++) {   
             sequence[i] = sequence[i - 1] - i;   
             if (sequence[i] <= 0 || contains(sequence, sequence[i], i - 1)) {   
                sequence[i] = sequence[i - 1] + i;   
             }   
             System.out.println(sequence[i]);   
          }   
       }   
       public static boolean contains(int[] sequence, int value, int endIndex) {   
          for (int i = 0; i < endIndex; i++) {   
             if (sequence[i] == value) {   
                return true;   
             }   
          }   
          return false;   
       }   
    }   


