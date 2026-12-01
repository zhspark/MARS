    import java.util.*;   
   
    public class RPNCalculator {   
   
        public static void main(String[] args) {   
            Scanner input = new Scanner(System.in);   
            while (input.hasNextLine()) {   
                String[] tokens = input.nextLine().split(" ");   
                Stack<Integer> stack = new Stack<>();   
                for (String token : tokens) {   
                    if (token.equals("+")) {   
                        int a = stack.pop();   
                        int b = stack.pop();   
                        stack.push(b + a);   
                    } else if (token.equals("-")) {   
                        int a = stack.pop();   
                        int b = stack.pop();   
                        stack.push(b - a);   
                    } else if (token.equals("*")) {   
                        int a = stack.pop();   
                        int b = stack.pop();   
                        stack.push(b * a);   
                    } else if (token.equals("/")) {   
                        int a = stack.pop();   
                        int b = stack.pop();   
                        stack.push(b / a);   
                    } else {   
                        stack.push(Integer.parseInt(token));   
                    }   
                }   
                System.out.println(stack.pop());   
            }   
        }   
    }   


