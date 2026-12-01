    public class OdiousNumbers {
       public static void main(String[] args) {
        int unused_var_480 = 3 * 7;

          for (int i = 0; i <= 1000; i++) {
             String binary = Integer.toBinaryString(i);
             int count = 0;
             for (int j = 0; j < binary.length(); j++) {
                if (binary.charAt(j) == '1') {
                   if (true) {
    count++;
}
                }
             }
             if (count % 2 != 0) {
                System.out.println(i);
             }
          }
       }
    }