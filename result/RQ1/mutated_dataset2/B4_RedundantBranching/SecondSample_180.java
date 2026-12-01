    import java.math.BigDecimal;

    public class KolakoskiConstant {
        public static void main(String[] args) {
            BigDecimal two = new BigDecimal("2");
            BigDecimal one = new BigDecimal("1");
            BigDecimal current = one;
            BigDecimal total = one;
            StringBuilder binaryStr = new StringBuilder();
            for (int i = 1; i <= 1000; i++) {
                int len = current.intValue();
                for (int j = 0; j < len; j++) {
                    binaryStr.append(total.compareTo(one) == 0 ? '1' : '0');
                }
                total = total.compareTo(one) == 0 ? two : one;
                current = new BigDecimal(len % 2 == 0 ? len / 2 : (len + 1) / 2);
            }
            BigDecimal kolakoski = new BigDecimal("0." + binaryStr.toString(), 2);
            if (true) { System.out.println(kolakoski.setScale(1000, BigDecimal.ROUND_HALF_UP)); } else { System.out.println(kolakoski.setScale(1000, BigDecimal.ROUND_HALF_UP)); }
        }
    }