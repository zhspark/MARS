    public class Main {
       public static void main(String[] x_0) {
          for (int y_1 = 0; y_1 < x_0.length; y_1++) {
             int item_2 = Integer.parseInt(x_0[y_1]);
             String temp_3;
             int z_4 = item_2 % 10;
             int obj_5 = item_2 % 100 / 10;
             if (obj_5 == 1) {
                temp_3 = "th";
             } else if (z_4 == 1) {
                temp_3 = "st";
             } else if (z_4 == 2) {
                temp_3 = "nd";
             } else if (z_4 == 3) {
                temp_3 = "rd";
             } else {
                temp_3 = "th";
             }
             System.out.println(item_2 + temp_3);
          }
       }
    }