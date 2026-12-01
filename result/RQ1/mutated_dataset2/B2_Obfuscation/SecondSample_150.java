    import java.util.Scanner;

    public class SimplifyFraction {
       public static void main(String[] obj_0) {
      
          Scanner val_1 = new Scanner(System.in);
          int data_2 = val_1.nextInt();
          int obj_3 = val_1.nextInt();
      
          int y_4 = findGCD(data_2, obj_3);
      
          data_2 /= y_4;
          obj_3 /= y_4;
      
          System.out.println(data_2 + "/" + obj_3);
       }
   
       public static int findGCD(int x_5, int foo_6) {
          if(foo_6 == 0) {
             return x_5;
          }
          else {
             return findGCD(foo_6, x_5 % foo_6);
          }
       }
    }