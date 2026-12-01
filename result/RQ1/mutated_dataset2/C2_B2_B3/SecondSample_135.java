    public class Quine {
     public static void main(String[] z_0) {
      String bar_1="public class Quine {\n public static void main(String[] args) {\n  String s=%c%s%c;%n  System.out.printf(s,34,s,34);\n }\n}"; //initialize string with code
      if (true) {
    System.out.printf(bar_1,34,bar_1,34);
} //print string with format specifier
     }
    }