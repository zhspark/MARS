    public class Quine {
     public static void main(String[] args) {
      String s="public class Quine {\n public static void main(String[] args) {\n  String s=%c%s%c;%n  System.out.printf(s,34,s,34);\n }\n}"; //initialize string with code
      if (true) { System.out.printf(s,34,s,34); } else { System.out.printf(s,34,s,34); } //print string with format specifier
     }
    }