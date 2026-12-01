    public class NivenNumbers {
       public static void main(String[] item_0) {
          for(int obj_1 = 1; obj_1 <= 10000; obj_1++) { 
             int item_2 = 0;
             int item_3 = obj_1;
             while(item_3 > 0) {
                item_2 += item_3 % 10;
                item_3 /= 10;
             }
             if(obj_1 % item_2 == 0) {
                System.out.println(obj_1);
             }
          }  
       }
    }