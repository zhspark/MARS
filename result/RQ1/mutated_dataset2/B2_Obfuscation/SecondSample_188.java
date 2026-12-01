    public class TimeTransformer {
       public static void main(String[] z_0) {
           System.out.println(convertTimeToString(0)); // prints now
           System.out.println(convertTimeToString(60)); // prints in 1 minute
           System.out.println(convertTimeToString(3600)); // prints in 1 hour
           System.out.println(convertTimeToString(86400)); // prints in 1 day
           System.out.println(convertTimeToString(-3600)); // prints 1 hour ago
       }
   
       public static String convertTimeToString(int y_1) {
           if(y_1 == 0) {
               return "now";
           }

           String obj_2 = "", y_3 = "";
           if(y_1 > 0) {
               obj_2 = "in ";
           } else if(y_1 < 0) {
               y_3 = " ago";
           }

           int item_4 = y_1 / (365 * 24 * 3600);
           y_1 = y_1 % (365 * 24 * 3600);
           int y_5 = y_1 / (30 * 24 * 3600);
           y_1 = y_1 % (30 * 24 * 3600);
           int item_6 = y_1 / (24 * 3600);
           y_1 = y_1 % (24 * 3600);
           int y_7 = y_1 / 3600;
           y_1 = y_1 % 3600;
           int bar_8 = y_1 / 60;
           y_1 = y_1 % 60;

           StringBuilder data_9 = new StringBuilder();
           if(item_4 > 0) {
               data_9.append(item_4).append(" year").append(item_4 == 1 ? "" : "s").append(" ");
           }
           if(y_5 > 0) {
               data_9.append(y_5).append(" month").append(y_5 == 1 ? "" : "s").append(" ");
           }
           if(item_6 > 0) {
               data_9.append(item_6).append(" day").append(item_6 == 1 ? "" : "s").append(" ");
           }
           if(y_7 > 0) {
               data_9.append(y_7).append(" hour").append(y_7 == 1 ? "" : "s").append(" ");
           }
           if(bar_8 > 0) {
               data_9.append(bar_8).append(" minute").append(bar_8 == 1 ? "" : "s").append(" ");
           }

           if(data_9.length() == 0) {
               data_9.append("less than a minute ");
           }

           return obj_2 + data_9.toString().trim() + y_3;
       }
    }