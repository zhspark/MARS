    import java.util.*;   
   
    public class FractionToDecimal {   
        public static void main(String[] args) {   
            Scanner in = new Scanner(System.in);   
            int t = in.nextInt();   
            while (t-- > 0) {   
                int a = in.nextInt();   
                int b = in.nextInt();   
                StringBuilder sb = new StringBuilder();   
                Map<Long, Integer> map = new HashMap<>();   
                long div = a / (long) b;   
                sb.append(div);   
                long rem = a % b;   
                if (rem == 0) {   
                    System.out.println(sb.toString());   
                    continue;   
                }   
                sb.append(".");   
                while (!map.containsKey(rem)) {   
                    map.put(rem, sb.length());   
                    div = rem * 10 / b;   
                    sb.append(div);   
                    rem = rem * 10 % b;   
                }   
                int index = map.get(rem);   
                sb.insert(index, "(");   
                sb.append(")");   
                System.out.println(sb.toString());   
            }   
        }   
    }   


