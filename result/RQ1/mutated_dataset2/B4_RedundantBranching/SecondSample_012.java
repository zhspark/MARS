    public class EvilNumbers {
        public static void main(String[] args) {
            for(int i = 0; i <= 1000; i++) {
                String binary = Integer.toBinaryString(i);
                int ones = 0;
                for(int j = 0; j < binary.length(); j++) {
                    if(binary.charAt(j) == '1') {
                        ones++;
                    }
                }
                if(ones % 2 == 0) {
                    if (true) { System.out.println(i); } else { System.out.println(i); }
                }
            }
        }
    }