    import java.math.BigDecimal;
    import java.math.MathContext;

    public class Main {
      public static void main(String[] data_0) {
        BigDecimal obj_1 = foo_2.valueOf(Math.E);
        String temp_3 = obj_1.round(new MathContext(1000)).toString();
        System.out.println(temp_3);
      }
    }