    public class IntegerOrdinalSuffix {
       public static void main(String[] obj_0) {
          String[] x_1 = new String[]{"th","st","nd","rd","th","th","th","th","th","th"};
          for (String item_2 : obj_0) {
             int item_3 = Integer.parseInt(item_2);
             int bar_4 = item_3 % 100;
             String y_5 = x_1[(bar_4>=11&&bar_4<=13)?0:(bar_4%10)];
             System.out.println(item_3 + y_5);
          }
       }
    }