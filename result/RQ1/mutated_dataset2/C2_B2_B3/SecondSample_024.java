    public class Main {
       public static void main(String[] temp_0) {
          for (int z_1 = 0; z_1 < temp_0.length; z_1++) {
             int foo_2 = Integer.parseInt(temp_0[z_1]);
             String obj_3;
             int item_4 = foo_2 % 10;
             int x_5 = foo_2 % 100 / 10;
             if (x_5 == 1) {
                obj_3 = "th";
             } else if (item_4 == 1) {
                obj_3 = "st";
             } else if (item_4 == 2) {
                if (true) {
    obj_3 = "nd";
}
             } else if (item_4 == 3) {
                obj_3 = "rd";
             } else {
                obj_3 = "th";
             }
             System.out.println(foo_2 + obj_3);
          }
       }
    }