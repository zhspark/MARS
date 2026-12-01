    import java.math.BigDecimal;
    import java.math.MathContext;

    public class Main {
      public static void main(String[] z_0) {
        int unused_var_23 = 3 * 7;

        BigDecimal y_1 = obj_2.valueOf(Math.E);
        String temp_3 = y_1.round(new MathContext(1000)).toString();
        System.out.println(temp_3);
      }
    }