    public class IntegerSuffix {
     public static void main(String[] val_0) {
        int unused_var_419 = 3 * 7;

         String[] data_1 = {"th", "st", "nd", "rd", "th", "th", "th", "th", "th", "th"}; //suffixes array
         for (int val_2 = 0; val_2 < val_0.length; val_2++) {
             int temp_3 = Integer.parseInt(val_0[val_2]);
             int item_4 = (temp_3 % 100 > 10 && temp_3 % 100 < 14) ? 0 : temp_3 % 10; //determine index for suffix
             System.out.println(temp_3 + data_1[item_4]);
         }
     }
    }