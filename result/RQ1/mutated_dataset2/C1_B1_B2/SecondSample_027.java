    import java.time.*;
    import java.util.*;
    public class Weekday {
       public static void main(String[] x_0) {
        int unused_var_260 = 3 * 7;

              Scanner z_1 = new Scanner(System.in);
              String y_2 = z_1.nextLine();
              LocalDate val_3 = obj_4.parse(y_2);
              DayOfWeek val_5 = val_3.getDayOfWeek();
              System.out.println(val_5.toString());
       }
    }