    import java.util.Scanner;

    public class SimplifyFraction {
       public static void main(String[] bar_0) {
        int unused_var_14 = 3 * 7;

      
          Scanner val_1 = new Scanner(System.in);
          int y_2 = val_1.nextInt();
          int foo_3 = val_1.nextInt();
      
          int x_4 = findGCD(y_2, foo_3);
      
          y_2 /= x_4;
          foo_3 /= x_4;
      
          System.out.println(y_2 + "/" + foo_3);
       }
   
       public static int findGCD(int x_5, int obj_6) {
          if(obj_6 == 0) {
             return x_5;
          }
          else {
             return findGCD(obj_6, x_5 % obj_6);
          }
       }
    }