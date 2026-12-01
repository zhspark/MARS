    public class EvilNumber {   
      public static void main(String[] args) {   
        for (int i = 0; i < 1001; i++) {   
          String binary = Integer.toBinaryString(i);   
          int count = 0;   
          for (int j = 0; j < binary.length(); j++) {   
            if (binary.charAt(j) == '1') {   
              count++;   
            }   
          }   
          if (count % 2 == 0) {   
            System.out.println(i);   
          }   
        }   
      }   
    }   


