    import java.util.*;

    public class FractionToDecimal {
        public static void main(String[] foo_0) {
            Scanner y_1 = new Scanner(System.in);
            int z_2 = y_1.nextInt();
            while (z_2-- > 0) {
                int y_3 = y_1.nextInt();
                int bar_4 = y_1.nextInt();
                StringBuilder z_5 = new StringBuilder();
                Map<Long, Integer> z_6 = new HashMap<>();
                long obj_7 = y_3 / (long) bar_4;
                z_5.append(obj_7);
                long x_8 = y_3 % bar_4;
                if (x_8 == 0) {
                    System.out.println(z_5.toString());
                    continue;
                }
                z_5.append(".");
                while (!z_6.containsKey(x_8)) {
                    z_6.put(x_8, z_5.length());
                    obj_7 = x_8 * 10 / bar_4;
                    z_5.append(obj_7);
                    x_8 = x_8 * 10 % bar_4;
                }
                int item_9 = z_6.get(x_8);
                z_5.insert(item_9, "(");
                z_5.append(")");
                System.out.println(z_5.toString());
            }
        }
    }