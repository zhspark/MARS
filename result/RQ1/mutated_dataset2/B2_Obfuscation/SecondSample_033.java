    public class LeapYear {
       public static void main(String[] y_0) {
          for (int obj_1 = 1800; obj_1 <= 2400; obj_1++) {
             if ((obj_1 % 4 == 0 && obj_1 % 100 != 0) || (obj_1 % 400 == 0)) {
                System.out.print(obj_1 + " ");
             }
          }
       }
    }