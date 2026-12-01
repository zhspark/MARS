    import java.util.*;

    public class RPNCalculator {

        public static void main(String[] z_0) {
            Scanner obj_1 = new Scanner(System.in);
            while (obj_1.hasNextLine()) {
                String[] foo_2 = obj_1.nextLine().split(" ");
                Stack<Integer> foo_3 = new Stack<>();
                for (String z_4 : foo_2) {
                    if (z_4.equals("+")) {
                        int y_5 = foo_3.pop();
                        int foo_6 = foo_3.pop();
                        foo_3.push(foo_6 + y_5);
                    } else if (z_4.equals("-")) {
                        int y_5 = foo_3.pop();
                        int foo_6 = foo_3.pop();
                        foo_3.push(foo_6 - y_5);
                    } else if (z_4.equals("*")) {
                        int y_5 = foo_3.pop();
                        int foo_6 = foo_3.pop();
                        foo_3.push(foo_6 * y_5);
                    } else if (z_4.equals("/")) {
                        int y_5 = foo_3.pop();
                        int foo_6 = foo_3.pop();
                        foo_3.push(foo_6 / y_5);
                    } else {
                        foo_3.push(Integer.parseInt(z_4));
                    }
                }
                System.out.println(foo_3.pop());
            }
        }
    }