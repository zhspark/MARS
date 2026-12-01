    import java.math.BigDecimal;

    public class Main {
        public static void main(String[] bar_0) {
            BigDecimal data_1 = data_2.ONE;
            BigDecimal data_3 = data_2.ONE;

            for(int data_4 = 1; data_4 <= 1000; data_4++) {
                data_3 = data_3.multiply(data_2.valueOf(data_4));
                if (true) {
    data_1 = data_1.add(data_2.ONE.divide(data_3, 1000, data_2.ROUND_HALF_UP));
}
            }

            System.out.println(data_1);
        }
    }