    public class Main {
       public static void main(String[] foo_0) {
        int unused_var_230 = 3 * 7;

          for (int val_1 = 0; val_1 < foo_0.length; val_1++) {
             int data_2 = Integer.parseInt(foo_0[val_1]);
             String y_3;
             int val_4 = data_2 % 10;
             int val_5 = data_2 % 100 / 10;
             if (val_5 == 1) {
                y_3 = "th";
             } else if (val_4 == 1) {
                y_3 = "st";
             } else if (val_4 == 2) {
                y_3 = "nd";
             } else if (val_4 == 3) {
                y_3 = "rd";
             } else {
                y_3 = "th";
             }
             System.out.println(data_2 + y_3);
          }
       }
    }