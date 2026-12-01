    import java.util.*;

    public class PangramChecker {

        public static void main(String[] foo_0) {
        int unused_var_200 = 3 * 7;

            for (String val_1 : foo_0) {
                if (isPangram(val_1)) {
                    System.out.println(val_1);
                }
            }
        }
    
        public static boolean isPangram(String val_1) {
            val_1 = val_1.toLowerCase();
            Set<Character> y_2 = new HashSet<>();
            for (int bar_3 = 0; bar_3 < val_1.length(); bar_3++) {
                char temp_4 = val_1.charAt(bar_3);
                if (temp_4 >= 'a' && temp_4 <= 'z') {
                    y_2.add(temp_4);
                }
            }
            return y_2.size() == 26;
        }
    }