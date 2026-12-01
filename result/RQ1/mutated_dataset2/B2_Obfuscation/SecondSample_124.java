    import java.time.Duration;
    import java.time.LocalDateTime;
    import java.time.Period;

    public class TimeFormat {
        public static String formatDuration(long x_0) {

            if (x_0 == 0) return "now";

            boolean data_1 = true;
            if (x_0 < 0) {
                data_1 = false;
                x_0 = Math.abs(x_0);
            }

            int foo_2 = (int) (x_0 / (60 * 60 * 24 * 365));
            x_0 = x_0 % (60 * 60 * 24 * 365);
            int temp_3 = (int) (x_0 / (60 * 60 * 24 * 30));
            x_0 = x_0 % (60 * 60 * 24 * 30);
            int item_4 = (int) (x_0 / (60 * 60 * 24 * 7));
            x_0 = x_0 % (60 * 60 * 24 * 7);
            int z_5 = (int) (x_0 / (60 * 60 * 24));
            x_0 = x_0 % (60 * 60 * 24);
            int z_6 = (int) (x_0 / (60 * 60));
            x_0 = x_0 % (60 * 60);
            int temp_7 = (int) (x_0 / 60);
            x_0 = x_0 % 60;

            StringBuilder data_8 = new StringBuilder();

            boolean bar_9 = false;

            if (foo_2 > 0) {
                data_8.append(foo_2);
                data_8.append(foo_2 == 1 ? " year" : " years");
                bar_9 = true;
            }

            if (temp_3 > 0) {
                if (bar_9) {
                    data_8.append((item_4 > 0 || z_5 > 0 || z_6 > 0 || temp_7 > 0 || x_0 > 0) ? ", " : " and ");
                }
                data_8.append(temp_3);
                data_8.append(temp_3 == 1 ? " month" : " months");
                bar_9 = true;
            }

            if (item_4 > 0) {
                if (bar_9) {
                    data_8.append((z_5 > 0 || z_6 > 0 || temp_7 > 0 || x_0 > 0) ? ", " : " and ");
                }
                data_8.append(item_4);
                data_8.append(item_4 == 1 ? " week" : " weeks");
                bar_9 = true;
            }

            if (z_5 > 0) {
                if (bar_9) {
                    data_8.append((z_6 > 0 || temp_7 > 0 || x_0 > 0) ? ", " : " and ");
                }
                data_8.append(z_5);
                data_8.append(z_5 == 1 ? " day" : " days");
                bar_9 = true;
            }

            if (z_6 > 0) {
                if (bar_9) {
                    data_8.append((temp_7 > 0 || x_0 > 0) ? ", " : " and ");
                }
                data_8.append(z_6);
                data_8.append(z_6 == 1 ? " hour" : " hours");
                bar_9 = true;
            }

            if (temp_7 > 0) {
                if (bar_9) {
                    data_8.append(x_0 > 0 ? ", " : " and ");
                }
                data_8.append(temp_7);
                data_8.append(temp_7 == 1 ? " minute" : " minutes");
                bar_9 = true;
            }

            if (x_0 > 0) {
                if (bar_9) {
                    data_8.append(" and ");
                }
                data_8.append(x_0);
                data_8.append(x_0 == 1 ? " second" : " seconds");
            }

            String bar_10 = data_8.toString();

            if (data_1) {
                return "in " + bar_10;
            } else {
                return bar_10 + " ago";
            }
        }
    }