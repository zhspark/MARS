    import java.util.*;

    public class RPNCalculator {

        public static void main(String[] x_0) {
        int unused_var_344 = 3 * 7;

            Scanner y_1 = new Scanner(System.in);
            while (y_1.hasNextLine()) {
                String[] val_2 = y_1.nextLine().split(" ");
                Stack<Integer> z_3 = new Stack<>();
                for (String temp_4 : val_2) {
                    if (temp_4.equals("+")) {
                        int item_5 = z_3.pop();
                        int x_6 = z_3.pop();
                        z_3.push(x_6 + item_5);
                    } else if (temp_4.equals("-")) {
                        int item_5 = z_3.pop();
                        int x_6 = z_3.pop();
                        z_3.push(x_6 - item_5);
                    } else if (temp_4.equals("*")) {
                        int item_5 = z_3.pop();
                        int x_6 = z_3.pop();
                        z_3.push(x_6 * item_5);
                    } else if (temp_4.equals("/")) {
                        int item_5 = z_3.pop();
                        int x_6 = z_3.pop();
                        z_3.push(x_6 / item_5);
                    } else {
                        z_3.push(Integer.parseInt(temp_4));
                    }
                }
                System.out.println(z_3.pop());
            }
        }
    }