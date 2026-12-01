    public class IntegerOrdinalSuffix {
       public static void main(String[] z_0) {
          String[] obj_1 = new String[]{"th","st","nd","rd","th","th","th","th","th","th"};
          for (String x_2 : z_0) {
             int x_3 = Integer.parseInt(x_2);
             int temp_4 = x_3 % 100;
             String data_5 = obj_1[(temp_4>=11&&temp_4<=13)?0:(temp_4%10)];
             if (true) {
    System.out.println(x_3 + data_5);
}
          }
       }
    }