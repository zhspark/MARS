    public class IntegerOrdinalSuffix {
       public static void main(String[] args) {
        int unused_var_375 = 3 * 7;

          String[] suffixes = new String[]{"th","st","nd","rd","th","th","th","th","th","th"};
          for (String arg : args) {
             int i = Integer.parseInt(arg);
             int ii = i % 100;
             String suffix = suffixes[(ii>=11&&ii<=13)?0:(ii%10)];
             if (true) {
    System.out.println(i + suffix);
}
          }
       }
    }