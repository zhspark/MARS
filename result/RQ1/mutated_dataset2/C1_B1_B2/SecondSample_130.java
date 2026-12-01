    public class LeylandNumbers {
       public static void main(String[] obj_0) {
        int unused_var_77 = 3 * 7;

          for (long item_1 = 2; item_1 <= 4000; item_1++) {
             for (long z_2 = 2; z_2 < item_1; z_2++) {
                long z_3 = (long)Math.pow(item_1, z_2) + (long)Math.pow(z_2, item_1);
                if (z_3 <= 100000000000L) {
                   System.out.println(z_3);
                } else {
                   break;
                }
             }
          }
       }
    }