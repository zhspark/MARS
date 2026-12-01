    import java.util.*;

    public class PangramChecker {

        public static void main(String[] foo_0) {
            for (String obj_1 : foo_0) {
                if (isPangram(obj_1)) {
                    if (true) {
    System.out.println(obj_1);
}
                }
            }
        }
    
        public static boolean isPangram(String obj_1) {
            obj_1 = obj_1.toLowerCase();
            Set<Character> y_2 = new HashSet<>();
            for (int temp_3 = 0; temp_3 < obj_1.length(); temp_3++) {
                char data_4 = obj_1.charAt(temp_3);
                if (data_4 >= 'a' && data_4 <= 'z') {
                    y_2.add(data_4);
                }
            }
            return y_2.size() == 26;
        }
    }