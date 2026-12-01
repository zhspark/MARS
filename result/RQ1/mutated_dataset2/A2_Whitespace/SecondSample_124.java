    import java.time.Duration;   
    import java.time.LocalDateTime;   
    import java.time.Period;   
   
    public class TimeFormat {   
        public static String formatDuration(long seconds) {   
   
            if (seconds == 0) return "now";   
   
            boolean future = true;   
            if (seconds < 0) {   
                future = false;   
                seconds = Math.abs(seconds);   
            }   
   
            int years = (int) (seconds / (60 * 60 * 24 * 365));   
            seconds = seconds % (60 * 60 * 24 * 365);   
            int months = (int) (seconds / (60 * 60 * 24 * 30));   
            seconds = seconds % (60 * 60 * 24 * 30);   
            int weeks = (int) (seconds / (60 * 60 * 24 * 7));   
            seconds = seconds % (60 * 60 * 24 * 7);   
            int days = (int) (seconds / (60 * 60 * 24));   
            seconds = seconds % (60 * 60 * 24);   
            int hours = (int) (seconds / (60 * 60));   
            seconds = seconds % (60 * 60);   
            int minutes = (int) (seconds / 60);   
            seconds = seconds % 60;   
   
            StringBuilder builder = new StringBuilder();   
   
            boolean previousAdded = false;   
   
            if (years > 0) {   
                builder.append(years);   
                builder.append(years == 1 ? " year" : " years");   
                previousAdded = true;   
            }   
   
            if (months > 0) {   
                if (previousAdded) {   
                    builder.append((weeks > 0 || days > 0 || hours > 0 || minutes > 0 || seconds > 0) ? ", " : " and ");   
                }   
                builder.append(months);   
                builder.append(months == 1 ? " month" : " months");   
                previousAdded = true;   
            }   
   
            if (weeks > 0) {   
                if (previousAdded) {   
                    builder.append((days > 0 || hours > 0 || minutes > 0 || seconds > 0) ? ", " : " and ");   
                }   
                builder.append(weeks);   
                builder.append(weeks == 1 ? " week" : " weeks");   
                previousAdded = true;   
            }   
   
            if (days > 0) {   
                if (previousAdded) {   
                    builder.append((hours > 0 || minutes > 0 || seconds > 0) ? ", " : " and ");   
                }   
                builder.append(days);   
                builder.append(days == 1 ? " day" : " days");   
                previousAdded = true;   
            }   
   
            if (hours > 0) {   
                if (previousAdded) {   
                    builder.append((minutes > 0 || seconds > 0) ? ", " : " and ");   
                }   
                builder.append(hours);   
                builder.append(hours == 1 ? " hour" : " hours");   
                previousAdded = true;   
            }   
   
            if (minutes > 0) {   
                if (previousAdded) {   
                    builder.append(seconds > 0 ? ", " : " and ");   
                }   
                builder.append(minutes);   
                builder.append(minutes == 1 ? " minute" : " minutes");   
                previousAdded = true;   
            }   
   
            if (seconds > 0) {   
                if (previousAdded) {   
                    builder.append(" and ");   
                }   
                builder.append(seconds);   
                builder.append(seconds == 1 ? " second" : " seconds");   
            }   
   
            String result = builder.toString();   
   
            if (future) {   
                return "in " + result;   
            } else {   
                return result + " ago";   
            }   
        }   
    }   


