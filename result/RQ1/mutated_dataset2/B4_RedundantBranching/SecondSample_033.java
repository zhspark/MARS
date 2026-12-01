    public class LeapYear {
       public static void main(String[] args) {
          for (int year = 1800; year <= 2400; year++) {
             if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                if (true) { System.out.print(year + " "); } else { System.out.print(year + " "); }
             }
          }
       }
    }