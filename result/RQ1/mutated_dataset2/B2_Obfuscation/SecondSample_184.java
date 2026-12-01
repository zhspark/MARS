    public class LuckyNumbers {
     public static void main(String[] y_0) {
     int[] data_1 = new int[1000];
     for(int obj_2 = 0; obj_2 < data_1.length; obj_2++) {
     data_1[obj_2] = 2*obj_2 + 1;
     }
     for(int z_3 = 2; z_3 <= data_1.length; z_3++) {
     for(int obj_2 = z_3-1; obj_2 < data_1.length; obj_2 += z_3-1) {
     data_1[obj_2] = 0;
     }
     }
     int val_4 = 0;
     for(int obj_2 = 0; obj_2 < data_1.length; obj_2++) {
     if(data_1[obj_2] != 0) {
     System.out.print(data_1[obj_2] + " ");
     val_4++;
     if(val_4 == 1000) {
     break;
     }
     }
     }
     }
    }