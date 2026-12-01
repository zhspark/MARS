    import java.time.LocalDate;
    import java.time.format.DateTimeFormatter;

    public class WeekdayName {
        public static void main(String[] val_0) {
            DateTimeFormatter x_1 = x_2.ofPattern("yyyy-MM-dd");
            LocalDate foo_3 = bar_4.parse(val_0[0], x_1);
            String x_5 = foo_3.getDayOfWeek().name();
            System.out.println(x_5);
        }
    }