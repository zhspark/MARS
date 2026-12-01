    import java.util.*;

    public class PangramChecker {

        public static void main(String[] x_0) {
            for (String x_1 : x_0) {
                if (isPangram(x_1)) {
                    System.out.println(x_1);
                }
            }
        }
    
        public static boolean isPangram(String x_1) {
            x_1 = x_1.toLowerCase();
            Set<Character> temp_2 = new HashSet<>();
            for (int y_3 = 0; y_3 < x_1.length(); y_3++) {
                char item_4 = x_1.charAt(y_3);
                if (item_4 >= 'a' && item_4 <= 'z') {
                    temp_2.add(item_4);
                }
            }
            return temp_2.size() == 26;
        }
    }