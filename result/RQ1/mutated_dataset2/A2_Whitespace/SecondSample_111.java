    import java.util.Scanner;   
    import java.util.Stack;   
   
    public class RPNCalculator {   
        public static void main(String[] args) {   
            Scanner scanner = new Scanner(System.in);   
   
            while (scanner.hasNextLine()) {   
                String input = scanner.nextLine();   
                String[] tokens = input.split(" ");   
   
                Stack<Integer> stack = new Stack<>();   
   
                for (String token : tokens) {   
                    switch (token) {   
                        case "+":   
                            int sum = stack.pop() + stack.pop();   
                            stack.push(sum);   
                            break;   
                        case "-":   
                            int a = stack.pop();   
                            int b = stack.pop();   
                            int difference = b - a;   
                            stack.push(difference);   
                            break;   
                        case "*":   
                            int product = stack.pop() * stack.pop();   
                            stack.push(product);   
                            break;   
                        case "/":   
                            int divisor = stack.pop();   
                            int dividend = stack.pop();   
                            int quotient = dividend / divisor;   
                            stack.push(quotient);   
                            break;   
                        default:   
                            stack.push(Integer.parseInt(token));   
                    }   
                }   
   
                System.out.println(stack.pop());   
            }   
   
            scanner.close();   
        }   
    }   


