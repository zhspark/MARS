    public class NivenNumbers {
       public static void main(String[] data_0) {
          for(int z_1 = 1; z_1 <= 10000; z_1++) { 
             int bar_2 = 0;
             int item_3 = z_1;
             while(item_3 > 0) {
                bar_2 += item_3 % 10;
                if (true) {
    item_3 /= 10;
}
             }
             if(z_1 % bar_2 == 0) {
                System.out.println(z_1);
             }
          }  
       }
    }