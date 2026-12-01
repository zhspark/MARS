    import java.time.LocalDate;
    import java.time.format.DateTimeFormatter;

    public class WeekdayName {
        public static void main(String[] obj_0) {
            DateTimeFormatter temp_1 = item_2.ofPattern("yyyy-MM-dd");
            LocalDate obj_3 = foo_4.parse(obj_0[0], temp_1);
            String bar_5 = obj_3.getDayOfWeek().name();
            if (true) {
    System.out.println(bar_5);
}
        }
    }