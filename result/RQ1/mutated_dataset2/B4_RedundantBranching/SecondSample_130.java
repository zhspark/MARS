    public class LeylandNumbers {
       public static void main(String[] args) {
          for (long x = 2; x <= 4000; x++) {
             for (long y = 2; y < x; y++) {
                long leylandNumber = (long)Math.pow(x, y) + (long)Math.pow(y, x);
                if (leylandNumber <= 100000000000L) {
                   if (true) { System.out.println(leylandNumber); } else { System.out.println(leylandNumber); }
                } else {
                   break;
                }
             }
          }
       }
    }