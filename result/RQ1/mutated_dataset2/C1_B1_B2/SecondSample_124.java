    import java.time.Duration;
    import java.time.LocalDateTime;
    import java.time.Period;

    public class TimeFormat {
        public static String formatDuration(long val_0) {
        int unused_var_467 = 3 * 7;


            if (val_0 == 0) return "now";

            boolean item_1 = true;
            if (val_0 < 0) {
                item_1 = false;
                val_0 = Math.abs(val_0);
            }

            int z_2 = (int) (val_0 / (60 * 60 * 24 * 365));
            val_0 = val_0 % (60 * 60 * 24 * 365);
            int obj_3 = (int) (val_0 / (60 * 60 * 24 * 30));
            val_0 = val_0 % (60 * 60 * 24 * 30);
            int val_4 = (int) (val_0 / (60 * 60 * 24 * 7));
            val_0 = val_0 % (60 * 60 * 24 * 7);
            int item_5 = (int) (val_0 / (60 * 60 * 24));
            val_0 = val_0 % (60 * 60 * 24);
            int y_6 = (int) (val_0 / (60 * 60));
            val_0 = val_0 % (60 * 60);
            int bar_7 = (int) (val_0 / 60);
            val_0 = val_0 % 60;

            StringBuilder bar_8 = new StringBuilder();

            boolean data_9 = false;

            if (z_2 > 0) {
                bar_8.append(z_2);
                bar_8.append(z_2 == 1 ? " year" : " years");
                data_9 = true;
            }

            if (obj_3 > 0) {
                if (data_9) {
                    bar_8.append((val_4 > 0 || item_5 > 0 || y_6 > 0 || bar_7 > 0 || val_0 > 0) ? ", " : " and ");
                }
                bar_8.append(obj_3);
                bar_8.append(obj_3 == 1 ? " month" : " months");
                data_9 = true;
            }

            if (val_4 > 0) {
                if (data_9) {
                    bar_8.append((item_5 > 0 || y_6 > 0 || bar_7 > 0 || val_0 > 0) ? ", " : " and ");
                }
                bar_8.append(val_4);
                bar_8.append(val_4 == 1 ? " week" : " weeks");
                data_9 = true;
            }

            if (item_5 > 0) {
                if (data_9) {
                    bar_8.append((y_6 > 0 || bar_7 > 0 || val_0 > 0) ? ", " : " and ");
                }
                bar_8.append(item_5);
                bar_8.append(item_5 == 1 ? " day" : " days");
                data_9 = true;
            }

            if (y_6 > 0) {
                if (data_9) {
                    bar_8.append((bar_7 > 0 || val_0 > 0) ? ", " : " and ");
                }
                bar_8.append(y_6);
                bar_8.append(y_6 == 1 ? " hour" : " hours");
                data_9 = true;
            }

            if (bar_7 > 0) {
                if (data_9) {
                    bar_8.append(val_0 > 0 ? ", " : " and ");
                }
                bar_8.append(bar_7);
                bar_8.append(bar_7 == 1 ? " minute" : " minutes");
                data_9 = true;
            }

            if (val_0 > 0) {
                if (data_9) {
                    bar_8.append(" and ");
                }
                bar_8.append(val_0);
                bar_8.append(val_0 == 1 ? " second" : " seconds");
            }

            String obj_10 = bar_8.toString();

            if (item_1) {
                return "in " + obj_10;
            } else {
                return obj_10 + " ago";
            }
        }
    }