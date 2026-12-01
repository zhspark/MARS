    public class LeylandNumbers {
       public static void main(String[] item_0) {
          for (long item_1 = 2; item_1 <= 4000; item_1++) {
             for (long obj_2 = 2; obj_2 < item_1; obj_2++) {
                long foo_3 = (long)Math.pow(item_1, obj_2) + (long)Math.pow(obj_2, item_1);
                if (foo_3 <= 100000000000L) {
                   if (true) {
    System.out.println(foo_3);
}
                } else {
                   break;
                }
             }
          }
       }
    }