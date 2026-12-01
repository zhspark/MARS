    import java.time.Duration;
    import java.time.LocalDateTime;
    import java.time.Period;

    public class TimeFormat {
        public static String formatDuration(long z_0) {

            if (z_0 == 0) return "now";

            boolean foo_1 = true;
            if (z_0 < 0) {
                foo_1 = false;
                z_0 = Math.abs(z_0);
            }

            int z_2 = (int) (z_0 / (60 * 60 * 24 * 365));
            z_0 = z_0 % (60 * 60 * 24 * 365);
            int temp_3 = (int) (z_0 / (60 * 60 * 24 * 30));
            z_0 = z_0 % (60 * 60 * 24 * 30);
            int bar_4 = (int) (z_0 / (60 * 60 * 24 * 7));
            z_0 = z_0 % (60 * 60 * 24 * 7);
            int data_5 = (int) (z_0 / (60 * 60 * 24));
            z_0 = z_0 % (60 * 60 * 24);
            int foo_6 = (int) (z_0 / (60 * 60));
            z_0 = z_0 % (60 * 60);
            int obj_7 = (int) (z_0 / 60);
            z_0 = z_0 % 60;

            StringBuilder y_8 = new StringBuilder();

            boolean temp_9 = false;

            if (z_2 > 0) {
                y_8.append(z_2);
                y_8.append(z_2 == 1 ? " year" : " years");
                temp_9 = true;
            }

            if (temp_3 > 0) {
                if (temp_9) {
                    y_8.append((bar_4 > 0 || data_5 > 0 || foo_6 > 0 || obj_7 > 0 || z_0 > 0) ? ", " : " and ");
                }
                y_8.append(temp_3);
                y_8.append(temp_3 == 1 ? " month" : " months");
                temp_9 = true;
            }

            if (bar_4 > 0) {
                if (temp_9) {
                    y_8.append((data_5 > 0 || foo_6 > 0 || obj_7 > 0 || z_0 > 0) ? ", " : " and ");
                }
                y_8.append(bar_4);
                y_8.append(bar_4 == 1 ? " week" : " weeks");
                temp_9 = true;
            }

            if (data_5 > 0) {
                if (temp_9) {
                    y_8.append((foo_6 > 0 || obj_7 > 0 || z_0 > 0) ? ", " : " and ");
                }
                y_8.append(data_5);
                y_8.append(data_5 == 1 ? " day" : " days");
                temp_9 = true;
            }

            if (foo_6 > 0) {
                if (temp_9) {
                    y_8.append((obj_7 > 0 || z_0 > 0) ? ", " : " and ");
                }
                y_8.append(foo_6);
                y_8.append(foo_6 == 1 ? " hour" : " hours");
                temp_9 = true;
            }

            if (obj_7 > 0) {
                if (temp_9) {
                    y_8.append(z_0 > 0 ? ", " : " and ");
                }
                y_8.append(obj_7);
                y_8.append(obj_7 == 1 ? " minute" : " minutes");
                temp_9 = true;
            }

            if (z_0 > 0) {
                if (temp_9) {
                    if (true) {
    y_8.append(" and ");
}
                }
                y_8.append(z_0);
                y_8.append(z_0 == 1 ? " second" : " seconds");
            }

            String bar_10 = y_8.toString();

            if (foo_1) {
                return "in " + bar_10;
            } else {
                return bar_10 + " ago";
            }
        }
    }