    import java.math.BigDecimal;   
   
    public class PiPrinter {   
      public static void main(String[] args) {   
        BigDecimal pi = computePi(1000);   
        System.out.println(pi);   
      }   
   
      private static BigDecimal computePi(final int SCALE) {   
        BigDecimal arctan1_5 = arctan(5, SCALE);   
        BigDecimal arctan1_239 = arctan(239, SCALE);   
        BigDecimal pi = arctan1_5.multiply(BigDecimal.valueOf(4)).subtract(arctan1_239).multiply(BigDecimal.valueOf(4));   
        return pi.setScale(SCALE, BigDecimal.ROUND_HALF_UP);   
      }   
   
      private static BigDecimal arctan(int inverseX, int SCALE) {   
        BigDecimal result, numer, term;   
        BigDecimal invX = BigDecimal.valueOf(inverseX);   
        BigDecimal invX2 = BigDecimal.valueOf(inverseX * inverseX);   
        numer = BigDecimal.ONE.divide(invX, SCALE, BigDecimal.ROUND_HALF_UP);   
   
        result = numer;   
        int i = 1;   
        do {   
          numer = numer.divide(invX2, SCALE, BigDecimal.ROUND_HALF_UP);   
          int denom = 2 * i + 1;   
          term = numer.divide(BigDecimal.valueOf(denom), SCALE, BigDecimal.ROUND_HALF_UP);   
          if ((i % 2) != 0)   
            result = result.subtract(term);   
          else   
            result = result.add(term);   
          i++;   
        } while (term.compareTo(BigDecimal.ZERO) != 0);   
        return result;   
      }   
    }   


