    import java.util.Scanner;
    import java.util.Stack;

    public class RPNCalculator {
        public static void main(String[] z_0) {
            Scanner temp_1 = new Scanner(System.in);

            while (temp_1.hasNextLine()) {
                String z_2 = temp_1.nextLine();
                String[] y_3 = z_2.split(" ");

                Stack<Integer> val_4 = new Stack<>();

                for (String temp_5 : y_3) {
                    switch (temp_5) {
                        case "+":
                            int z_6 = val_4.pop() + val_4.pop();
                            val_4.push(z_6);
                            break;
                        case "-":
                            int x_7 = val_4.pop();
                            int data_8 = val_4.pop();
                            int temp_9 = data_8 - x_7;
                            val_4.push(temp_9);
                            break;
                        case "*":
                            int x_10 = val_4.pop() * val_4.pop();
                            val_4.push(x_10);
                            break;
                        case "/":
                            int val_11 = val_4.pop();
                            int temp_12 = val_4.pop();
                            int data_13 = temp_12 / val_11;
                            val_4.push(data_13);
                            break;
                        default:
                            val_4.push(Integer.parseInt(temp_5));
                    }
                }

                System.out.println(val_4.pop());
            }

            temp_1.close();
        }
    }