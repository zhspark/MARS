    public class OdiousNumbers {   
       public static void main(String[] args) {   
          for (int i = 0; i <= 1000; i++) {   
             int count = 0;   
             for (int j = i; j > 0; j >>= 1) {   
                count += j & 1;   
             }   
             if (count % 2 == 1) {   
                System.out.println(i);   
             }   
          }   
       }   
    }   


