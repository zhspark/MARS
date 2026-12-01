    import java.time.*;
    import java.util.*;
    public class Weekday {
       public static void main(String[] x_0) {
              Scanner foo_1 = new Scanner(System.in);
              String z_2 = foo_1.nextLine();
              LocalDate bar_3 = data_4.parse(z_2);
              DayOfWeek foo_5 = bar_3.getDayOfWeek();
              System.out.println(foo_5.toString());
       }
    }