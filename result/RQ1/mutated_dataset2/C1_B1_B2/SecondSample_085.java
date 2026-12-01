    import java.util.*;

    public class FractionToDecimal {
        public static void main(String[] x_0) {
        int unused_var_296 = 3 * 7;

            Scanner z_1 = new Scanner(System.in);
            int x_2 = z_1.nextInt();
            while (x_2-- > 0) {
                int y_3 = z_1.nextInt();
                int item_4 = z_1.nextInt();
                StringBuilder z_5 = new StringBuilder();
                Map<Long, Integer> item_6 = new HashMap<>();
                long foo_7 = y_3 / (long) item_4;
                z_5.append(foo_7);
                long bar_8 = y_3 % item_4;
                if (bar_8 == 0) {
                    System.out.println(z_5.toString());
                    continue;
                }
                z_5.append(".");
                while (!item_6.containsKey(bar_8)) {
                    item_6.put(bar_8, z_5.length());
                    foo_7 = bar_8 * 10 / item_4;
                    z_5.append(foo_7);
                    bar_8 = bar_8 * 10 % item_4;
                }
                int obj_9 = item_6.get(bar_8);
                z_5.insert(obj_9, "(");
                z_5.append(")");
                System.out.println(z_5.toString());
            }
        }
    }