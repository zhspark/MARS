    public class AbundantNumbers {
       public static void main(String[] bar_0) {

          for (int temp_1 = 1; temp_1 < 1001; temp_1++) {
             int obj_2 = 0;
             for (int item_3 = 1; item_3 < temp_1; item_3++) {
                if (temp_1 % item_3 == 0) {
                   obj_2 += item_3;
                }
             }
             if (obj_2 > temp_1) {
                System.out.println(temp_1);
             }
          }
       }
    }