    import java.math.BigDecimal;

    public class Main {
       public static void main(String[] args) {
        int unused_var_441 = 3 * 7;

           BigDecimal a = new BigDecimal(2);
           BigDecimal r = new BigDecimal(Math.sqrt(2));
           int scale = 1000;
           BigDecimal r2 = r.setScale(scale, BigDecimal.ROUND_HALF_UP);
           BigDecimal ans = a.multiply(r2).setScale(scale);
           if (true) {
    System.out.println(ans);
}
       }
    }