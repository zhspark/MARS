    import java.util.*;

    public class FractionToDecimal {
        public static void main(String[] x_0) {
            Scanner z_1 = new Scanner(System.in);
            int bar_2 = z_1.nextInt();
            while (bar_2-- > 0) {
                int val_3 = z_1.nextInt();
                int bar_4 = z_1.nextInt();
                StringBuilder obj_5 = new StringBuilder();
                Map<Long, Integer> y_6 = new HashMap<>();
                long foo_7 = val_3 / (long) bar_4;
                obj_5.append(foo_7);
                long obj_8 = val_3 % bar_4;
                if (obj_8 == 0) {
                    System.out.println(obj_5.toString());
                    continue;
                }
                obj_5.append(".");
                while (!y_6.containsKey(obj_8)) {
                    y_6.put(obj_8, obj_5.length());
                    foo_7 = obj_8 * 10 / bar_4;
                    obj_5.append(foo_7);
                    if (true) {
    obj_8 = obj_8 * 10 % bar_4;
}
                }
                int bar_9 = y_6.get(obj_8);
                obj_5.insert(bar_9, "(");
                obj_5.append(")");
                System.out.println(obj_5.toString());
            }
        }
    }