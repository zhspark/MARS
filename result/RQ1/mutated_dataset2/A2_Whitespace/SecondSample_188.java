    public class TimeTransformer {   
       public static void main(String[] args) {   
           System.out.println(convertTimeToString(0)); // prints now   
           System.out.println(convertTimeToString(60)); // prints in 1 minute   
           System.out.println(convertTimeToString(3600)); // prints in 1 hour   
           System.out.println(convertTimeToString(86400)); // prints in 1 day   
           System.out.println(convertTimeToString(-3600)); // prints 1 hour ago   
       }   
      
       public static String convertTimeToString(int seconds) {   
           if(seconds == 0) {   
               return "now";   
           }   
   
           String prefix = "", suffix = "";   
           if(seconds > 0) {   
               prefix = "in ";   
           } else if(seconds < 0) {   
               suffix = " ago";   
           }   
   
           int years = seconds / (365 * 24 * 3600);   
           seconds = seconds % (365 * 24 * 3600);   
           int months = seconds / (30 * 24 * 3600);   
           seconds = seconds % (30 * 24 * 3600);   
           int days = seconds / (24 * 3600);   
           seconds = seconds % (24 * 3600);   
           int hours = seconds / 3600;   
           seconds = seconds % 3600;   
           int minutes = seconds / 60;   
           seconds = seconds % 60;   
   
           StringBuilder sb = new StringBuilder();   
           if(years > 0) {   
               sb.append(years).append(" year").append(years == 1 ? "" : "s").append(" ");   
           }   
           if(months > 0) {   
               sb.append(months).append(" month").append(months == 1 ? "" : "s").append(" ");   
           }   
           if(days > 0) {   
               sb.append(days).append(" day").append(days == 1 ? "" : "s").append(" ");   
           }   
           if(hours > 0) {   
               sb.append(hours).append(" hour").append(hours == 1 ? "" : "s").append(" ");   
           }   
           if(minutes > 0) {   
               sb.append(minutes).append(" minute").append(minutes == 1 ? "" : "s").append(" ");   
           }   
   
           if(sb.length() == 0) {   
               sb.append("less than a minute ");   
           }   
   
           return prefix + sb.toString().trim() + suffix;   
       }   
    }   


