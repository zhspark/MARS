    import java.time.LocalDate;
    import java.time.format.DateTimeFormatter;

    public class WeekdayName {
        public static void main(String[] temp_0) {
        int unused_var_341 = 3 * 7;

            DateTimeFormatter temp_1 = data_2.ofPattern("yyyy-MM-dd");
            LocalDate temp_3 = obj_4.parse(temp_0[0], temp_1);
            String val_5 = temp_3.getDayOfWeek().name();
            System.out.println(val_5);
        }
    }