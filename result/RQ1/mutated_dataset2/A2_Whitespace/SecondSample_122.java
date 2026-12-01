    public class VanEckSequence {   
       public static void main(String[] args) {   
           int[] seq = new int[1000];   
           seq[0] = 0;   
           for (int i = 1; i < seq.length; i++) {   
               int last = seq[i-1];   
               int prev = -1;   
               for (int j = i-2; j >= 0; j--) {   
                   if (seq[j] == last) {   
                       prev = j;   
                       break;   
                   }   
               }   
               if (prev == -1) {   
                   seq[i] = 0;   
               } else {   
                   seq[i] = i-1-prev;   
               }   
               System.out.println(seq[i]);   
           }   
       }   
    }   


