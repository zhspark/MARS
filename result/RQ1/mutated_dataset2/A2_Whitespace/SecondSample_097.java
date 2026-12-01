    public class LeapYear {   
       public static void main(String[] args) {   
          int startYear = 1800;   
          int endYear = 2400;   
          for(int year=startYear; year<=endYear; year++) {   
             if (year % 4 == 0) {   
                if (year % 100 == 0) {   
                   if (year % 400 == 0) {   
                      System.out.print(year + ", ");   
                   }   
                }   
                else {   
                   System.out.print(year + ", ");   
                }   
             }   
          }   
       }   
    }   


