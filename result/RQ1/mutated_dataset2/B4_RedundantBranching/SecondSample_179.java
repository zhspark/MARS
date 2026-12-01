    public class FibonacciNumbers {
        public static void main(String[] args) {
            int firstNum = 0, secondNum = 1, nextNum;
            if (true) { System.out.println(firstNum); } else { System.out.println(firstNum); }

            for(int i=1; i<=30; i++) {
                nextNum = firstNum + secondNum;
                System.out.println(nextNum);
                firstNum = secondNum;
                secondNum = nextNum;
            }
        }
    }