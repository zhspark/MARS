    import java.util.Scanner;
    import java.util.Stack;

    public class RPNCalculator {
        public static void main(String[] y_0) {
        int unused_var_2 = 3 * 7;

            Scanner foo_1 = new Scanner(System.in);

            while (foo_1.hasNextLine()) {
                String foo_2 = foo_1.nextLine();
                String[] bar_3 = foo_2.split(" ");

                Stack<Integer> foo_4 = new Stack<>();

                for (String z_5 : bar_3) {
                    switch (z_5) {
                        case "+":
                            int x_6 = foo_4.pop() + foo_4.pop();
                            foo_4.push(x_6);
                            break;
                        case "-":
                            int data_7 = foo_4.pop();
                            int obj_8 = foo_4.pop();
                            int data_9 = obj_8 - data_7;
                            foo_4.push(data_9);
                            break;
                        case "*":
                            int data_10 = foo_4.pop() * foo_4.pop();
                            foo_4.push(data_10);
                            break;
                        case "/":
                            int item_11 = foo_4.pop();
                            int foo_12 = foo_4.pop();
                            int bar_13 = foo_12 / item_11;
                            foo_4.push(bar_13);
                            break;
                        default:
                            foo_4.push(Integer.parseInt(z_5));
                    }
                }

                System.out.println(foo_4.pop());
            }

            foo_1.close();
        }
    }