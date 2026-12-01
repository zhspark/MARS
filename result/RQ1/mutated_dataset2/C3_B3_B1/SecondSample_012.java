    public class EvilNumbers {
        public static void main(String[] args) {
        int unused_var_216 = 3 * 7;

            for(int i = 0; i <= 1000; i++) {
                String binary = Integer.toBinaryString(i);
                int ones = 0;
                for(int j = 0; j < binary.length(); j++) {
                    if(binary.charAt(j) == '1') {
                        if (true) {
    ones++;
}
                    }
                }
                if(ones % 2 == 0) {
                    System.out.println(i);
                }
            }
        }
    }