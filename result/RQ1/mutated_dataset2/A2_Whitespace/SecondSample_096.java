    import java.util.Scanner;   
   
    public class LuckyTickets {   
        public static void main(String[] args) {   
            Scanner scanner = new Scanner(System.in);   
            int numArguments = scanner.nextInt();   
            while (numArguments-- > 0) {   
                int d = scanner.nextInt();   
                int b = scanner.nextInt();   
                int maxSum = (b - 1) * d / 2; // Maximum sum possible   
                int[][][] dp = new int[2][maxSum + 1][b];   
                boolean curr = false, prev = true;   
                for (int i = 0; i < b; i++) {   
                    dp[0][0][i] = 1;   
                }   
                for (int i = 1; i < d; i++) {   
                    for (int j = 0; j <= maxSum; j++) {   
                        for (int k = 0; k < b; k++) {   
                            dp[curr][j][k] = 0;   
                            for (int l = 0; l < b; l++) {   
                                if (j >= l) {   
                                    dp[curr][j][k] += dp[prev][j-l][l];   
                                }   
                            }   
                        }   
                    }   
                    curr = !curr;   
                    prev = !prev;   
                }   
                int count = 0;   
                for (int i = 0; i <= maxSum; i++) {   
                    count += dp[prev][i][b-1] * dp[prev][i][b-1];   
                }   
                System.out.println(count);   
            }   
            scanner.close();   
        }   
    }   


