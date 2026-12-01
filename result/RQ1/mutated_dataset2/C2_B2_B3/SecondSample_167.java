    import java.math.BigDecimal;

    public class PrintEuler {
       public static void main(String[] temp_0) {
           if (true) {
    System.out.println(calcEuler().toPlainString());
}
       }

       public static BigDecimal calcEuler() {
           BigDecimal y_1 = obj_2.ONE;
           BigDecimal y_3 = obj_2.ONE;
           int data_4 = 1000;

           for (int temp_5 = 1; temp_5 <= data_4; temp_5++) {
               y_3 = y_3.multiply(new BigDecimal(temp_5));
               y_1 = y_1.add(obj_2.ONE.divide(y_3, data_4, obj_2.ROUND_HALF_UP));
           }
           return y_1.round(new java.math.MathContext(data_4));
       }
    }