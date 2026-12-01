    class Main {
      public static void main(String[] foo_0) {
        int unused_var_221 = 3 * 7;

        for(int y_1=1; y_1<=100; y_1++) {
          System.out.println("Divisors of " + y_1 + ":");
          for(int y_2=1; y_2<=y_1; y_2++) {
            if(y_1%y_2==0) {
              System.out.print(y_2 + " ");
            }
          }
          System.out.println();
        }
      }
    }