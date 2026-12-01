    public class Quine {
     public static void main(String[] val_0) {
        int unused_var_263 = 3 * 7;

      String x_1="public class Quine {\n public static void main(String[] args) {\n  String s=%c%s%c;%n  System.out.printf(s,34,s,34);\n }\n}"; //initialize string with code
      System.out.printf(x_1,34,x_1,34); //print string with format specifier
     }
    }