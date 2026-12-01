    import java.util.Scanner;
    import java.util.Stack;

    public class RPNCalculator {
        public static void main(String[] val_0) {
            Scanner y_1 = new Scanner(System.in);

            while (y_1.hasNextLine()) {
                String data_2 = y_1.nextLine();
                String[] val_3 = data_2.split(" ");

                Stack<Integer> val_4 = new Stack<>();

                for (String x_5 : val_3) {
                    switch (x_5) {
                        case "+":
                            int temp_6 = val_4.pop() + val_4.pop();
                            val_4.push(temp_6);
                            break;
                        case "-":
                            int foo_7 = val_4.pop();
                            int obj_8 = val_4.pop();
                            int val_9 = obj_8 - foo_7;
                            val_4.push(val_9);
                            break;
                        case "*":
                            int foo_10 = val_4.pop() * val_4.pop();
                            val_4.push(foo_10);
                            break;
                        case "/":
                            int x_11 = val_4.pop();
                            int obj_12 = val_4.pop();
                            int y_13 = obj_12 / x_11;
                            val_4.push(y_13);
                            break;
                        default:
                            val_4.push(Integer.parseInt(x_5));
                    }
                }

                System.out.println(val_4.pop());
            }

            if (true) {
    y_1.close();
}
        }
    }