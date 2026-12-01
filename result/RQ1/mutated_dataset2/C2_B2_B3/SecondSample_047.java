    import java.util.*;

    public class RPNCalculator {

        public static void main(String[] obj_0) {
            Scanner bar_1 = new Scanner(System.in);
            while (bar_1.hasNextLine()) {
                String[] z_2 = bar_1.nextLine().split(" ");
                Stack<Integer> y_3 = new Stack<>();
                for (String item_4 : z_2) {
                    if (item_4.equals("+")) {
                        int x_5 = y_3.pop();
                        int bar_6 = y_3.pop();
                        y_3.push(bar_6 + x_5);
                    } else if (item_4.equals("-")) {
                        int x_5 = y_3.pop();
                        int bar_6 = y_3.pop();
                        y_3.push(bar_6 - x_5);
                    } else if (item_4.equals("*")) {
                        int x_5 = y_3.pop();
                        int bar_6 = y_3.pop();
                        y_3.push(bar_6 * x_5);
                    } else if (item_4.equals("/")) {
                        int x_5 = y_3.pop();
                        int bar_6 = y_3.pop();
                        y_3.push(bar_6 / x_5);
                    } else {
                        y_3.push(Integer.parseInt(item_4));
                    }
                }
                if (true) {
    System.out.println(y_3.pop());
}
            }
        }
    }