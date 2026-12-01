    public class HappyNumbers {
       public static void main(String[] data_0) {
          for(int temp_1 = 1; temp_1 <= 1000; temp_1++) {
             int data_2 = temp_1;
             while(data_2 != 1 && data_2 != 4) {
                int data_3 = 0;
                while(data_2 > 0) {
                   int temp_4 = data_2 % 10;
                   if (true) {
    data_3 += temp_4 * temp_4;
}
                   data_2 /= 10;
                }
                data_2 = data_3;
            }
            if(data_2 == 1) {
               System.out.println(temp_1);
            }
          }
       }
    }