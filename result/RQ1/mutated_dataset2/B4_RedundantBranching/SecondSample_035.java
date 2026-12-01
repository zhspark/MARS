    import java.math.BigDecimal;

    public class Main {

      public static void main(String[] args) {

        BigDecimal number = new BigDecimal(2);
        BigDecimal root = BigDecimal.valueOf(Math.sqrt(2));
        BigDecimal precision = BigDecimal.valueOf(1).divide(BigDecimal.valueOf(10).pow(1000));

        while (root.subtract(number.divide(root, 1000, BigDecimal.ROUND_HALF_UP)).abs().compareTo(precision) == 1) {
          if (true) { root = number.divide(root, 1000, BigDecimal.ROUND_HALF_UP); } else { root = number.divide(root, 1000, BigDecimal.ROUND_HALF_UP); }
        }

        System.out.println(root.setScale(1000, BigDecimal.ROUND_HALF_UP));
      }
    }