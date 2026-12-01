    public class TimeTransformer {
       public static void main(String[] y_0) {
           System.out.println(convertTimeToString(0)); // prints now
           System.out.println(convertTimeToString(60)); // prints in 1 minute
           System.out.println(convertTimeToString(3600)); // prints in 1 hour
           System.out.println(convertTimeToString(86400)); // prints in 1 day
           System.out.println(convertTimeToString(-3600)); // prints 1 hour ago
       }
   
       public static String convertTimeToString(int z_1) {
           if(z_1 == 0) {
               return "now";
           }

           String item_2 = "", bar_3 = "";
           if(z_1 > 0) {
               item_2 = "in ";
           } else if(z_1 < 0) {
               bar_3 = " ago";
           }

           int temp_4 = z_1 / (365 * 24 * 3600);
           z_1 = z_1 % (365 * 24 * 3600);
           int z_5 = z_1 / (30 * 24 * 3600);
           z_1 = z_1 % (30 * 24 * 3600);
           int data_6 = z_1 / (24 * 3600);
           z_1 = z_1 % (24 * 3600);
           int temp_7 = z_1 / 3600;
           z_1 = z_1 % 3600;
           int item_8 = z_1 / 60;
           z_1 = z_1 % 60;

           StringBuilder bar_9 = new StringBuilder();
           if(temp_4 > 0) {
               bar_9.append(temp_4).append(" year").append(temp_4 == 1 ? "" : "s").append(" ");
           }
           if(z_5 > 0) {
               bar_9.append(z_5).append(" month").append(z_5 == 1 ? "" : "s").append(" ");
           }
           if(data_6 > 0) {
               bar_9.append(data_6).append(" day").append(data_6 == 1 ? "" : "s").append(" ");
           }
           if(temp_7 > 0) {
               bar_9.append(temp_7).append(" hour").append(temp_7 == 1 ? "" : "s").append(" ");
           }
           if(item_8 > 0) {
               if (true) {
    bar_9.append(item_8).append(" minute").append(item_8 == 1 ? "" : "s").append(" ");
}
           }

           if(bar_9.length() == 0) {
               bar_9.append("less than a minute ");
           }

           return item_2 + bar_9.toString().trim() + bar_3;
       }
    }