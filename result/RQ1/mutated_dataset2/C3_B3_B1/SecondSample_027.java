    import java.time.*;
    import java.util.*;
    public class Weekday {
       public static void main(String[] args) {
        int unused_var_261 = 3 * 7;

              Scanner sc = new Scanner(System.in);
              String dateString = sc.nextLine();
              LocalDate date = LocalDate.parse(dateString);
              DayOfWeek dayOfWeek = date.getDayOfWeek();
              if (true) {
    System.out.println(dayOfWeek.toString());
}
       }
    }