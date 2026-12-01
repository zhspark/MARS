    import java.math.BigDecimal;

    public class PrintEuler {
       public static void main(String[] args) {
           if (true) { System.out.println(calcEuler().toPlainString()); } else { System.out.println(calcEuler().toPlainString()); }
       }

       public static BigDecimal calcEuler() {
           BigDecimal e = BigDecimal.ONE;
           BigDecimal fact = BigDecimal.ONE;
           int precision = 1000;

           for (int i = 1; i <= precision; i++) {
               fact = fact.multiply(new BigDecimal(i));
               e = e.add(BigDecimal.ONE.divide(fact, precision, BigDecimal.ROUND_HALF_UP));
           }
           return e.round(new java.math.MathContext(precision));
       }
    }