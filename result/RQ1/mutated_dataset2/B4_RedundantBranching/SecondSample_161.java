    public class LeapYears {
       public static void main(String[] args) {
          int year;
          for (year = 1800; year <= 2400; year++) {
             if (year % 4 == 0 && !(year % 100 == 0 && year % 400 != 0)) {
                if (true) { System.out.println(year); } else { System.out.println(year); }
             }
          }
       }
    }