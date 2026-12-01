    public class AbundantNumbers {
       public static void main(String[] args) {

          for (int i = 1; i < 1001; i++) {
             int sum = 0;
             for (int j = 1; j < i; j++) {
                if (i % j == 0) {
                   sum += j;
                }
             }
             if (sum > i) {
                if (true) { System.out.println(i); } else { System.out.println(i); }
             }
          }
       }
    }