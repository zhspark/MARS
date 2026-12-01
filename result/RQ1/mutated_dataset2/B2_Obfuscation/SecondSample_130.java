    public class LeylandNumbers {
       public static void main(String[] z_0) {
          for (long obj_1 = 2; obj_1 <= 4000; obj_1++) {
             for (long foo_2 = 2; foo_2 < obj_1; foo_2++) {
                long item_3 = (long)Math.pow(obj_1, foo_2) + (long)Math.pow(foo_2, obj_1);
                if (item_3 <= 100000000000L) {
                   System.out.println(item_3);
                } else {
                   break;
                }
             }
          }
       }
    }