    import java.time.*;

    public class TimeTransformer {
       public static String toDurationString(long duration) {
          if (duration == 0) {
             return "now";
          }
          String prefix = duration > 0 ? "in " : "";
          String suffix = duration < 0 ? " ago" : "";
          duration = Math.abs(duration);
          long years = duration / (365 * 24 * 60 * 60);
          duration %= 365 * 24 * 60 * 60;
          long months = duration / (30 * 24 * 60 * 60);
          duration %= 30 * 24 * 60 * 60;
          long weeks = duration / (7 * 24 * 60 * 60);
          duration %= 7 * 24 * 60 * 60;
          long days = duration / (24 * 60 * 60);
          duration %= 24 * 60 * 60;
          long hours = duration / (60 * 60);
          duration %= 60 * 60;
          long minutes = duration / 60;
          duration %= 60;
          long seconds = duration;
          StringBuilder sb = new StringBuilder(prefix);
          if (years > 0) {
             sb.append(years).append(years == 1 ? " year" : " years").append(" ");
          }
          if (months > 0) {
             sb.append(months).append(months == 1 ? " month" : " months").append(" ");
          }
          if (weeks > 0) {
             sb.append(weeks).append(weeks == 1 ? " week" : " weeks").append(" ");
          }
          if (days > 0) {
             sb.append(days).append(days == 1 ? " day" : " days").append(" ");
          }
          if (hours > 0) {
             sb.append(hours).append(hours == 1 ? " hour" : " hours").append(" ");
          }
          if (minutes > 0) {
             sb.append(minutes).append(minutes == 1 ? " minute" : " minutes").append(" ");
          }
          if (seconds > 0 || sb.length() == prefix.length()) {
             sb.append(seconds).append(seconds == 1 ? " second" : " seconds");
          }
          sb.append(suffix);
          return sb.toString().trim();
       }
    }