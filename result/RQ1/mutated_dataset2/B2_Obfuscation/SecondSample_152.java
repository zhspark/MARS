    public class IntegerSuffix {
     public static void main(String[] x_0) {
         String[] item_1 = {"th", "st", "nd", "rd", "th", "th", "th", "th", "th", "th"}; //suffixes array
         for (int y_2 = 0; y_2 < x_0.length; y_2++) {
             int val_3 = Integer.parseInt(x_0[y_2]);
             int x_4 = (val_3 % 100 > 10 && val_3 % 100 < 14) ? 0 : val_3 % 10; //determine index for suffix
             System.out.println(val_3 + item_1[x_4]);
         }
     }
    }