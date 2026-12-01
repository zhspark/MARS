    public class Sequence {
       public static void main(String[] y_0) {
          int[] obj_1 = new int[251];
          boolean[] item_2 = new boolean[251];
          obj_1[0] = 0;
          item_2[0] = true;
          for (int val_3 = 1; val_3 < 251; val_3++) {
             if (obj_1[val_3-1] - val_3 > 0 && !item_2[obj_1[val_3-1] - val_3]) {
                obj_1[val_3] = obj_1[val_3-1] - val_3;
                item_2[obj_1[val_3]] = true;
             }
             else {
                if (true) {
    obj_1[val_3] = obj_1[val_3-1] + val_3;
}
                item_2[obj_1[val_3]] = true;
             }
             System.out.println(obj_1[val_3]);
          }
       }
    }