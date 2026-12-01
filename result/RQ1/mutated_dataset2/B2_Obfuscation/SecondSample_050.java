    public class CollatzConjecture {
       public static void main(String[] z_0) {
          for (int obj_1 = 1; obj_1 <= 1000; obj_1++) {
             int temp_2 = 0;
             while (obj_1 != 1) {
                if (obj_1 % 2 == 0)
                   obj_1 /= 2;
                else
                   obj_1 = obj_1 * 3 + 1;
                temp_2++;
             }
             System.out.println(temp_2);
          }
       }
    }