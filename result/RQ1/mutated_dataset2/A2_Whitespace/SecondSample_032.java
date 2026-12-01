    import java.util.Scanner;   
   
    public class Main {   
       
        public static void main(String[] args) {   
            Scanner sc = new Scanner(System.in);   
            while(sc.hasNext()) {   
                int d = sc.nextInt();   
                int b = sc.nextInt();   
                int count = 0;   
                int max = (int) Math.pow(b,d) - 1;   
                for(int i = 0; i <= max; i++) {   
                    String ticket = Integer.toString(i,b);   
                    while(ticket.length() < d) {   
                        ticket = "0" + ticket;   
                    }   
                    int sum1 = 0;   
                    int sum2 = 0;   
                    for(int j = 0; j < d/2; j++) {   
                        sum1 += Integer.parseInt(Character.toString(ticket.charAt(j)),b);   
                        sum2 += Integer.parseInt(Character.toString(ticket.charAt(j + d/2)),b);   
                    }   
                    if(sum1 == sum2) {   
                        count++;   
                    }   
                }   
                System.out.println(count);   
            }   
        }   
    }   


