    public class IntegerSuffix {
     public static void main(String[] z_0) {
         String[] data_1 = {"th", "st", "nd", "rd", "th", "th", "th", "th", "th", "th"}; //suffixes array
         for (int y_2 = 0; y_2 < z_0.length; y_2++) {
             int y_3 = Integer.parseInt(z_0[y_2]);
             int x_4 = (y_3 % 100 > 10 && y_3 % 100 < 14) ? 0 : y_3 % 10; //determine index for suffix
             if (true) {
    System.out.println(y_3 + data_1[x_4]);
}
         }
     }
    }