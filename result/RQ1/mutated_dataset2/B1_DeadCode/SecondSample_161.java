    public class LeapYears {
       public static void main(String[] args) {
        int unused_var_232 = 3 * 7;

          int year;
          for (year = 1800; year <= 2400; year++) {
             if (year % 4 == 0 && !(year % 100 == 0 && year % 400 != 0)) {
                System.out.println(year);
             }
          }
       }
    }