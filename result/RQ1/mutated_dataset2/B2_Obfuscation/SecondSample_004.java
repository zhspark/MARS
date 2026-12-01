    class Main {
      public static void main(String[] temp_0) {
        for(int x_1=1; x_1<=100; x_1++) {
          System.out.println("Divisors of " + x_1 + ":");
          for(int x_2=1; x_2<=x_1; x_2++) {
            if(x_1%x_2==0) {
              System.out.print(x_2 + " ");
            }
          }
          System.out.println();
        }
      }
    }