    import java.time.LocalDate;
    import java.time.format.DateTimeFormatter;

    public class WeekdayName {
        public static void main(String[] args) {
        int unused_var_340 = 3 * 7;

            DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate date = LocalDate.parse(args[0], dateFormat);
            String weekday = date.getDayOfWeek().name();
            System.out.println(weekday);
        }
    }