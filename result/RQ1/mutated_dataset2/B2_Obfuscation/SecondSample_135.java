    public class Quine {
     public static void main(String[] x_0) {
      String y_1="public class Quine {\n public static void main(String[] args) {\n  String s=%c%s%c;%n  System.out.printf(s,34,s,34);\n }\n}"; //initialize string with code
      System.out.printf(y_1,34,y_1,34); //print string with format specifier
     }
    }