    public class PerniciousNumbers {
       public static void main(String[] x_0) {
          for (int temp_1 = 0; temp_1 <= 10000; temp_1++) {
             String obj_2 = Integer.toBinaryString(temp_1);
             int y_3 = 0;
             for (int data_4 = 0; data_4 < obj_2.length(); data_4++) {
                if (obj_2.charAt(data_4) == '1') {
                   y_3++;
                }
             }
             boolean y_5 = true;
             for (int data_4 = 2; data_4 <= y_3 / 2; data_4++) {
                if (y_3 % data_4 == 0) {
                   y_5 = false;
                   break;
                }
             }
             if (y_5 && y_3 > 1) {
                System.out.println(temp_1);
             }
          }
       }
    }