    public class Sequence {   
       public static void main(String[] args) {   
          int[] seq = new int[251];   
          boolean[] check = new boolean[251];   
          seq[0] = 0;   
          check[0] = true;   
          for (int i = 1; i < 251; i++) {   
             if (seq[i-1] - i > 0 && !check[seq[i-1] - i]) {   
                seq[i] = seq[i-1] - i;   
                check[seq[i]] = true;   
             }   
             else {   
                seq[i] = seq[i-1] + i;   
                check[seq[i]] = true;   
             }   
             System.out.println(seq[i]);   
          }   
       }   
    }   


