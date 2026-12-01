    public class OdiousNumbers {
       public static void main(String[] val_0) {
          for (int obj_1 = 0; obj_1 <= 1000; obj_1++) {
             String foo_2 = Integer.toBinaryString(obj_1);
             int obj_3 = 0;
             for (int obj_4 = 0; obj_4 < foo_2.length(); obj_4++) {
                if (foo_2.charAt(obj_4) == '1') {
                   if (true) {
    obj_3++;
}
                }
             }
             if (obj_3 % 2 != 0) {
                System.out.println(obj_1);
             }
          }
       }
    }