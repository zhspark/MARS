    public class IntegerOrdinalSuffix {
       public static void main(String[] bar_0) {
        int unused_var_374 = 3 * 7;

          String[] foo_1 = new String[]{"th","st","nd","rd","th","th","th","th","th","th"};
          for (String x_2 : bar_0) {
             int foo_3 = Integer.parseInt(x_2);
             int temp_4 = foo_3 % 100;
             String bar_5 = foo_1[(temp_4>=11&&temp_4<=13)?0:(temp_4%10)];
             System.out.println(foo_3 + bar_5);
          }
       }
    }