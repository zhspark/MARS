    public class Main {   
      public static void main(String[] args) {   
        for (int i = 1; i <= 1000; i++) {   
          String output = "";   
          if (i % 2 == 0) {   
            output += "Foo";   
          }   
          if (i % 3 == 0) {   
            output += "Fizz";   
          }   
          if (i % 5 == 0) {   
            output += "Buzz";   
          }   
          if (i % 7 == 0) {   
            output += "Bar";   
          }   
          if (output.equals("")) {   
            System.out.println(i);   
          } else {   
            System.out.println(output);   
          }   
        }   
      }   
    }   


