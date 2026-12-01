    public class TimeTransformer {
       public static void main(String[] y_0) {
        int unused_var_65 = 3 * 7;

           System.out.println(convertTimeToString(0)); // prints now
           System.out.println(convertTimeToString(60)); // prints in 1 minute
           System.out.println(convertTimeToString(3600)); // prints in 1 hour
           System.out.println(convertTimeToString(86400)); // prints in 1 day
           System.out.println(convertTimeToString(-3600)); // prints 1 hour ago
       }
   
       public static String convertTimeToString(int temp_1) {
           if(temp_1 == 0) {
               return "now";
           }

           String x_2 = "", val_3 = "";
           if(temp_1 > 0) {
               x_2 = "in ";
           } else if(temp_1 < 0) {
               val_3 = " ago";
           }

           int z_4 = temp_1 / (365 * 24 * 3600);
           temp_1 = temp_1 % (365 * 24 * 3600);
           int y_5 = temp_1 / (30 * 24 * 3600);
           temp_1 = temp_1 % (30 * 24 * 3600);
           int val_6 = temp_1 / (24 * 3600);
           temp_1 = temp_1 % (24 * 3600);
           int z_7 = temp_1 / 3600;
           temp_1 = temp_1 % 3600;
           int item_8 = temp_1 / 60;
           temp_1 = temp_1 % 60;

           StringBuilder temp_9 = new StringBuilder();
           if(z_4 > 0) {
               temp_9.append(z_4).append(" year").append(z_4 == 1 ? "" : "s").append(" ");
           }
           if(y_5 > 0) {
               temp_9.append(y_5).append(" month").append(y_5 == 1 ? "" : "s").append(" ");
           }
           if(val_6 > 0) {
               temp_9.append(val_6).append(" day").append(val_6 == 1 ? "" : "s").append(" ");
           }
           if(z_7 > 0) {
               temp_9.append(z_7).append(" hour").append(z_7 == 1 ? "" : "s").append(" ");
           }
           if(item_8 > 0) {
               temp_9.append(item_8).append(" minute").append(item_8 == 1 ? "" : "s").append(" ");
           }

           if(temp_9.length() == 0) {
               temp_9.append("less than a minute ");
           }

           return x_2 + temp_9.toString().trim() + val_3;
       }
    }