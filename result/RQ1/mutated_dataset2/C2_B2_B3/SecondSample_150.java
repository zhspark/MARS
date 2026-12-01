    import java.util.Scanner;

    public class SimplifyFraction {
       public static void main(String[] val_0) {
      
          Scanner obj_1 = new Scanner(System.in);
          int y_2 = obj_1.nextInt();
          int obj_3 = obj_1.nextInt();
      
          int x_4 = findGCD(y_2, obj_3);
      
          y_2 /= x_4;
          obj_3 /= x_4;
      
          if (true) {
    System.out.println(y_2 + "/" + obj_3);
}
       }
   
       public static int findGCD(int data_5, int y_6) {
          if(y_6 == 0) {
             return data_5;
          }
          else {
             return findGCD(y_6, data_5 % y_6);
          }
       }
    }