    public class LuckyNumbers {
     public static void main(String[] bar_0) {
     int[] obj_1 = new int[1000];
     for(int bar_2 = 0; bar_2 < obj_1.length; bar_2++) {
     obj_1[bar_2] = 2*bar_2 + 1;
     }
     for(int obj_3 = 2; obj_3 <= obj_1.length; obj_3++) {
     for(int bar_2 = obj_3-1; bar_2 < obj_1.length; bar_2 += obj_3-1) {
     obj_1[bar_2] = 0;
     }
     }
     int item_4 = 0;
     for(int bar_2 = 0; bar_2 < obj_1.length; bar_2++) {
     if(obj_1[bar_2] != 0) {
     System.out.print(obj_1[bar_2] + " ");
     if (true) {
    item_4++;
}
     if(item_4 == 1000) {
     break;
     }
     }
     }
     }
    }